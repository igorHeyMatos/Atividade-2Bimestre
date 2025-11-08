public class ConsumidorStrategy {

    // Usei o Strategy porque existem várias formas diferentes de realizar uma mesma
    // operação, e posso poder escolher dinamicamente qual usar sem alterar o código
    // principal.
    public static void main(String[] args) {
        ContextoRisco contexto = new ContextoRisco(1_000_000.0, 0.05, 0.99);

        ProcessadorRisco processador = new ProcessadorRisco();

        processador.setStrategy(new ValueAtRiskStrategy());
        processador.executarCalculo(contexto);

        processador.setStrategy(new ExpectedShortfallStrategy());
        processador.executarCalculo(contexto);

        processador.setStrategy(new StressTestingStrategy());
        processador.executarCalculo(contexto);
    }
}