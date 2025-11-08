class ProcessadorRisco {
    private RiscoStrategy strategy;

    public void setStrategy(RiscoStrategy strategy) {
        this.strategy = strategy;
        System.out.println("\n>> Estratégia de risco alterada para: " + strategy.getClass().getSimpleName());
    }

    public void executarCalculo(ContextoRisco ctx) {
        if (strategy == null) {
            System.out.println("Nenhuma estratégia definida!");
            return;
        }
        strategy.calcularRisco(ctx);
    }
}