interface Validador {
    String nome();

    int timeoutSegundos();

    ResultadoValidacao validar(NFeDocumento doc, ContextoValidacao ctx) throws Exception;

    default void setProximo(Validador proximo) {}
}