class ValidadorCertificado implements Validador {
    @Override public String nome() { return "VALIDADOR_CERTIFICADO"; }
    @Override public int timeoutSegundos() { return 3; }

    @Override
    public ResultadoValidacao validar(NFeDocumento doc, ContextoValidacao ctx) {
        Object flag = doc.campos.get("certExpirado");
        if (flag != null && (Boolean) flag) {
            ctx.validatorsToSkip.add("VALIDADOR_SEFAZ");
            return ResultadoValidacao.falha("Certificado expirado ou revogado");
        }
        return ResultadoValidacao.ok();
    }
}