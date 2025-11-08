import java.util.List;
import java.util.concurrent.*;

class ChainExecutor {
    private final List<Validador> chain;
    private final ExecutorService exec = Executors.newCachedThreadPool();

    public ChainExecutor(List<Validador> chain) {
        this.chain = chain;
    }

    public ResultadoValidacao executar(NFeDocumento doc) {
        ContextoValidacao ctx = new ContextoValidacao();

        for (Validador v : chain) {
            if (ctx.circuitBroken) {
                return ResultadoValidacao.falha("Circuit breaker: interrompido");
            }

            if (ctx.validatorsToSkip.contains(v.nome())) {
                System.out.println("Pulando validador (marcado): " + v.nome());
                continue;
            }

            if ((v.nome().equals("VALIDADOR_REGRAS_FISCAIS") || v.nome().equals("VALIDADOR_SEFAZ"))
                    && ctx.lastFailure) {
                System.out.println("Pulando " + v.nome() + " porque validações anteriores falharam.");
                continue;
            }

            System.out.println("Executando validador: " + v.nome());

            Callable<ResultadoValidacao> task = () -> {
                try {
                    ResultadoValidacao r = v.validar(doc, ctx);
                    return r == null ? ResultadoValidacao.falha("Validador retornou null") : r;
                } catch (Exception e) {
                    return ResultadoValidacao.falha("Exceção: " + e.getMessage());
                }
            };

            Future<ResultadoValidacao> future = exec.submit(task);
            ResultadoValidacao resultado;
            try {
                resultado = future.get(v.timeoutSegundos(), TimeUnit.SECONDS);
            } catch (TimeoutException te) {
                future.cancel(true);
                resultado = ResultadoValidacao.falha("Timeout de " + v.timeoutSegundos() + "s");
            } catch (Exception e) {
                resultado = ResultadoValidacao.falha("Erro de execução: " + e.getMessage());
            }

            if (!resultado.ok) {
                System.out.println("Validador " + v.nome() + " retornou FALHA: " + resultado.mensagem);
                ctx.failOccured();

                if (!ctx.rollbacks.isEmpty()) {
                    System.out.println("Realizando rollback por falha posterior...");
                    ctx.doRollbacks(doc);
                }

                continue;
            } else {
                ctx.resetLastFailureIfOk();
                System.out.println("Validador " + v.nome() + " OK.");
            }
        }

        if (ctx.circuitBroken) {
            return ResultadoValidacao.falha("Circuit breaker ativado. Execução interrompida.");
        }

        return ResultadoValidacao.ok();
    }

    public void shutdown() {
        exec.shutdown();
    }
}