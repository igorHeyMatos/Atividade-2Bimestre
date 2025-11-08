class ResultadoValidacao {
    final boolean ok;
    final String mensagem;

    private ResultadoValidacao(boolean ok, String mensagem) {
        this.ok = ok;
        this.mensagem = mensagem;
    }

    static ResultadoValidacao ok() {
        return new ResultadoValidacao(true, "OK");
    }

    static ResultadoValidacao falha(String msg) {
        return new ResultadoValidacao(false, msg);
    }

    @Override
    public String toString() {
        return ok ? "OK" : "FALHA: " + mensagem;
    }
}