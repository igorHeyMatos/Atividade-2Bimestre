public class ConsumidorAdapter {

    // Usei o Adapter porque o sistema novo precisava se comunicar com um sistema
    // legado, mas as interfaces eram incompatíveis.
    public static void main(String[] args) {
        SistemaBancarioLegado sistemaLegado = new SistemaBancarioLegado();
        ProcessadorTransacoes processador = new AdaptadorTransacoes(sistemaLegado);

        System.out.println("=== Transação pequena (deve aprovar) ===");
        RespostaTransacao r1 = processador.autorizar("1234-1234-1234", 500.00, "BRL");
        System.out.println(r1);

        System.out.println("\n=== Transação grande (deve negar) ===");
        RespostaTransacao r2 = processador.autorizar("9999-8888-7777", 5000.00, "USD");
        System.out.println(r2);

        System.out.println("\n=== Moeda desconhecida (tratamento genérico) ===");
        RespostaTransacao r3 = processador.autorizar("5555-1111-3333", 800.00, "BTC");
        System.out.println(r3);
    }
}