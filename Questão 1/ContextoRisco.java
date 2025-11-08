class ContextoRisco {
    double valorCarteira;
    double volatilidade;
    double confianca;

    public ContextoRisco(double valorCarteira, double volatilidade, double confianca) {
        this.valorCarteira = valorCarteira;
        this.volatilidade = volatilidade;
        this.confianca = confianca;
    }

    @Override
    public String toString() {
        return "ContextoRisco{" +
                "valorCarteira=" + valorCarteira +
                ", volatilidade=" + volatilidade +
                ", confianca=" + confianca +
                '}';
    }
}