class ValidadorSefaz implements Validador {
    @Override public String nome() { return "VALIDADOR_SEFAZ"; }
    @Override public int timeoutSegundos() { return 8; }

    @Override
    public ResultadoValidacao validar(NFeDocumento doc, ContextoValidacao ctx) throws InterruptedException {
        if (doc.xml.contains("<sefaz-fail>")) {
            return ResultadoValidacao.falha("Consulta SEFAZ retornou erro");
        }
        Thread.sleep(500);
        return ResultadoValidacao.ok();
    }
}