class EstadoAlertaAmarelo implements EstadoUsina {
    @Override
    public void executar(UsinaNuclear contexto, DadosReator dados) {
        if (dados.temperatura > 400 && dados.tempoAcima400C > 30) {
            contexto.setEstado(new EstadoAlertaVermelho());
        } else if (dados.temperatura <= 300) {
            contexto.setEstado(new EstadoOperacaoNormal());
        }
    }

    @Override
    public String getNome() {
        return "ALERTA_AMARELO";
    }
}