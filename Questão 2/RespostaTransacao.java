class RespostaTransacao {
    boolean aprovado;
    String codigoRetorno;
    String mensagem;
    String moeda;

    public RespostaTransacao(boolean aprovado, String codigoRetorno, String mensagem, String moeda) {
        this.aprovado = aprovado;
        this.codigoRetorno = codigoRetorno;
        this.mensagem = mensagem;
        this.moeda = moeda;
    }

    @Override
    public String toString() {
        return "RespostaTransacao{" +
                "aprovado=" + aprovado +
                ", codigoRetorno='" + codigoRetorno + '\'' +
                ", mensagem='" + mensagem + '\'' +
                ", moeda='" + moeda + '\'' +
                '}';
    }
}