class DadosReator {
    double temperatura;
    double pressao;
    double radiacao;
    boolean sistemaResfriamentoOk;
    int tempoAcima400C;
    boolean modoManutencao;

    public DadosReator(double temperatura, double pressao, double radiacao,
                       boolean sistemaResfriamentoOk, int tempoAcima400C, boolean modoManutencao) {
        this.temperatura = temperatura;
        this.pressao = pressao;
        this.radiacao = radiacao;
        this.sistemaResfriamentoOk = sistemaResfriamentoOk;
        this.tempoAcima400C = tempoAcima400C;
        this.modoManutencao = modoManutencao;
    }
}