class ValidadorSchema implements Validador {
    @Override public String nome() { return "VALIDADOR_SCHEMA"; }
    @Override public int timeoutSegundos() { return 5; }

    @Override
    public ResultadoValidacao validar(NFeDocumento doc, ContextoValidacao ctx) {
        if (doc.xml.contains("<bad-schema>")) {
            ctx.validatorsToSkip.add("VALIDADOR_SEFAZ");
            return ResultadoValidacao.falha("Schema inválido contra XSD");
        }
        return ResultadoValidacao.ok();
    }
}