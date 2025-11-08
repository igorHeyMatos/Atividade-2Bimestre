class EstadoManutencao implements EstadoUsina {
    @Override
    public void executar(UsinaNuclear contexto, DadosReator dados) {
        System.out.println("Sistema em modo de MANUTENÇÃO. Estados normais desativados.");
        if (!dados.modoManutencao) {
            contexto.setEstado(new EstadoDesligada());
        }
    }

    @Override
    public String getNome() {
        return "MANUTENCAO";
    }
}