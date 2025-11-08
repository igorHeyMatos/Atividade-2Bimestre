class UsinaNuclear {
    private EstadoUsina estado;

    public UsinaNuclear() {
        this.estado = new EstadoDesligada();
    }

    public void setEstado(EstadoUsina novoEstado) {
        System.out.println("Transição: " + estado.getNome() + " - " + novoEstado.getNome());
        this.estado = novoEstado;
    }

    public void atualizar(DadosReator dados) {
        if (dados.modoManutencao && !(estado instanceof EstadoManutencao)) {
            setEstado(new EstadoManutencao());
        }
        estado.executar(this, dados);
    }

    public String getNomeEstado() {
        return estado.getNome();
    }
}