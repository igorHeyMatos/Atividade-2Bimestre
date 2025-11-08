class ValueAtRiskStrategy implements RiscoStrategy {
    @Override
    public void calcularRisco(ContextoRisco contexto) {
        System.out.println("[Value at Risk] Calculando VaR...");
        double var = contexto.valorCarteira * contexto.volatilidade * 2.33;
        System.out.println("VaR estimado: R$ " + String.format("%.2f", var));
    }
}