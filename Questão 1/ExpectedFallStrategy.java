class ExpectedShortfallStrategy implements RiscoStrategy {
    @Override
    public void calcularRisco(ContextoRisco contexto) {
        System.out.println("[Expected Shortfall] Estimando perdas médias além do VaR...");
        double es = contexto.valorCarteira * contexto.volatilidade * 2.5;
        System.out.println("Expected Shortfall estimado: R$ " + String.format("%.2f", es));
    }
}