import java.util.HashMap;
import java.util.Map;

class AdaptadorTransacoes implements ProcessadorTransacoes {
    private final SistemaBancarioLegado legado;

    public AdaptadorTransacoes(SistemaBancarioLegado legado) {
        this.legado = legado;
    }

    @Override
    public RespostaTransacao autorizar(String cartao, double valor, String moeda) {
        HashMap<String, Object> parametros = new HashMap<>();

        parametros.put("numero_cartao", cartao);
        parametros.put("valor", valor);
        parametros.put("moeda_codigo", converterMoedaParaCodigo(moeda));
        parametros.put("canal_origem", "API_MODERNA"); 

        Map<String, Object> respostaLegado = legado.processarTransacao(parametros);

        return converterRespostaLegado(respostaLegado);
    }

    private int converterMoedaParaCodigo(String moeda) {
        switch (moeda.toUpperCase()) {
            case "USD": return 1;
            case "EUR": return 2;
            case "BRL": return 3;
            default: return 0; 
        }
    }

    private RespostaTransacao converterRespostaLegado(Map<String, Object> respostaLegado) {
        String status = (String) respostaLegado.get("status");
        String codigo = (String) respostaLegado.get("codigo");
        String mensagem = (String) respostaLegado.get("mensagem");
        String moeda = (String) respostaLegado.get("moeda");

        boolean aprovado = "APROVADO".equalsIgnoreCase(status);
        return new RespostaTransacao(aprovado, codigo, mensagem, moeda);
    }
}