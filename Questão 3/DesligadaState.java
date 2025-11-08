class EstadoDesligada implements EstadoUsina {
    @Override
    public void executar(UsinaNuclear contexto, DadosReator dados) {
        if (dados.temperatura > 50 && !dados.modoManutencao) {
            contexto.setEstado(new EstadoOperacaoNormal());
        }
    }

    @Override
    public String getNome() {
        return "DESLIGADA";
    }
}