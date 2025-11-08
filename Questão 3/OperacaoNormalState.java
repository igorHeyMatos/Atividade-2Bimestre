class EstadoOperacaoNormal implements EstadoUsina {
    @Override
    public void executar(UsinaNuclear contexto, DadosReator dados) {
        if (dados.temperatura > 300 && !dados.modoManutencao) {
            contexto.setEstado(new EstadoAlertaAmarelo());
        }
    }

    @Override
    public String getNome() {
        return "OPERACAO_NORMAL";
    }
}