import java.util.HashMap;
import java.util.Map;

class SistemaBancarioLegado {
    public Map<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        System.out.println("Processando no sistema legado com parâmetros: " + parametros);

        Map<String, Object> resposta = new HashMap<>();
        double valor = (double) parametros.get("valor");
        int codMoeda = (int) parametros.get("moeda_codigo");
        String moedaTexto = converterCodigoParaMoeda(codMoeda);

        if (valor <= 1000) {
            resposta.put("status", "APROVADO");
            resposta.put("codigo", "00");
            resposta.put("mensagem", "Transação aprovada em " + moedaTexto);
        } else {
            resposta.put("status", "NEGADO");
            resposta.put("codigo", "51");
            resposta.put("mensagem", "Saldo insuficiente para transação em " + moedaTexto);
        }

        resposta.put("moeda", moedaTexto);
        return resposta;
    }

    private String converterCodigoParaMoeda(int codigo) {
        switch (codigo) {
            case 1: return "USD";
            case 2: return "EUR";
            case 3: return "BRL";
            default: return "DESCONHECIDA";
        }
    }
}