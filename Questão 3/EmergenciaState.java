class EstadoEmergencia implements EstadoUsina {
    @Override
    public void executar(UsinaNuclear contexto, DadosReator dados) {
        System.out.println("Estado de EMERGÊNCIA! Intervenção imediata necessária.");

        if (dados.temperatura < 100 && dados.sistemaResfriamentoOk) {
            contexto.setEstado(new EstadoDesligada());
        }
    }

    @Override
    public String getNome() {
        return "EMERGENCIA";
    }
}