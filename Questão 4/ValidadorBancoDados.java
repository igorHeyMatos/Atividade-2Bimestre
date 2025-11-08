import java.util.UUID;

class ValidadorBancoDados implements Validador, Rollbackable {
    private String registroInseridoId = null;

    @Override public String nome() { return "VALIDADOR_BANCO"; }
    @Override public int timeoutSegundos() { return 5; }

    @Override
    public ResultadoValidacao validar(NFeDocumento doc, ContextoValidacao ctx) {
        if (doc.xml.contains("<dup>")) {
            return ResultadoValidacao.falha("Duplicidade detectada no banco (número já existe)");
        }

        registroInseridoId = UUID.randomUUID().toString();
        doc.campos.put("registroDB", registroInseridoId);
        System.out.println("Inserido registro DB id=" + registroInseridoId);

        ctx.registerRollback(() -> {
            rollback(doc, ctx);
        });

        return ResultadoValidacao.ok();
    }

    @Override
    public void rollback(NFeDocumento doc, ContextoValidacao ctx) {
        if (registroInseridoId != null) {
            System.out.println("Rollback DB: removendo registro " + registroInseridoId);
            doc.campos.remove("registroDB");
            registroInseridoId = null;
        }
    }
}