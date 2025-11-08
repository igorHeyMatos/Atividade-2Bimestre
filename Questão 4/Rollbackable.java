interface Rollbackable {
    void rollback(NFeDocumento doc, ContextoValidacao ctx);
}