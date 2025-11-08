class ValidadorRegrasFiscais implements Validador {
    @Override public String nome() { return "VALIDADOR_REGRAS_FISCAIS"; }
    @Override public int timeoutSegundos() { return 10; }

    @Override
    public ResultadoValidacao validar(NFeDocumento doc, ContextoValidacao ctx) {
        double base = 100.0;
        double imposto = base * 0.1; 
        doc.campos.put("impostoCalculado", imposto);

        ctx.registerRollback(() -> {
            System.out.println("Rollback: removendo impostoCalculado");
            doc.campos.remove("impostoCalculado");
        });

        if (imposto < 0) {
            return ResultadoValidacao.falha("Erro no cálculo de impostos");
        }
        return ResultadoValidacao.ok();
    }
}