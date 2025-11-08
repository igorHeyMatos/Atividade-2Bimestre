import java.util.Arrays;
import java.util.List;

public class ConsumidorChainValidacao {

    // Usei o Chain of Responsibility porque havia uma sequência de verificações ou
    // processos que poderiam tratar ou repassar uma solicitação para o próximo da
    // cadeia.
    public static void main(String[] args) {
        List<Validador> cadeia = Arrays.asList(
                new ValidadorSchema(),
                new ValidadorCertificado(),
                new ValidadorRegrasFiscais(),
                new ValidadorBancoDados(),
                new ValidadorSefaz());

        ChainExecutor executor = new ChainExecutor(cadeia);

        NFeDocumento doc1 = new NFeDocumento("<nfe>bom</nfe>");
        System.out.println("\n=== Execução 1: documento bom ===");
        ResultadoValidacao r1 = executor.executar(doc1);
        System.out.println("Resultado final: " + r1 + " Documento: " + doc1);

        NFeDocumento doc2 = new NFeDocumento("<nfe><bad-schema></nfe>");
        System.out.println("\n=== Execução 2: schema inválido (pula SEFAZ) ===");
        ResultadoValidacao r2 = executor.executar(doc2);
        System.out.println("Resultado final: " + r2 + " Documento: " + doc2);

        NFeDocumento doc3 = new NFeDocumento("<nfe><dup></nfe>");
        System.out.println("\n=== Execução 3: duplicidade no banco ===");
        ResultadoValidacao r3 = executor.executar(doc3);
        System.out.println("Resultado final: " + r3 + " Documento: " + doc3);

        NFeDocumento doc4 = new NFeDocumento("<nfe><sefaz-fail></nfe>");
        System.out.println("\n=== Execução 4: causar 3 falhas para ativar circuit breaker ===");
        executor.executar(new NFeDocumento("<nfe><bad-schema></nfe>"));
        executor.executar(new NFeDocumento("<nfe><dup></nfe>"));
        executor.executar(doc4);
        System.out.println("Depois de ativar circuit breaker, tenta um doc bom:");
        ResultadoValidacao rAfter = executor.executar(doc1);
        System.out.println("Resultado após CB: " + rAfter);

        executor.shutdown();
    }
}