class EstadoAlertaVermelho implements EstadoUsina {
    @Override
    public void executar(UsinaNuclear contexto, DadosReator dados) {
        if (!dados.sistemaResfriamentoOk) {
            contexto.setEstado(new EstadoEmergencia());
        } else if (dados.temperatura < 350) {
            contexto.setEstado(new EstadoAlertaAmarelo());
        }
    }

    @Override
    public String getNome() {
        return "ALERTA_VERMELHO";
    }
}