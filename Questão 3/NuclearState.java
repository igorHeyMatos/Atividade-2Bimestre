interface EstadoUsina {
    void executar(UsinaNuclear contexto, DadosReator dados);
    String getNome();
}