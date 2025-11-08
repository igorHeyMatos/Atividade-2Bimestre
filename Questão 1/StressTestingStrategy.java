class StressTestingStrategy implements RiscoStrategy {
    @Override
    public void calcularRisco(ContextoRisco contexto) {
        System.out.println("[Stress Testing] Simulando cenários extremos de mercado...");
        double stress = contexto.valorCarteira * (contexto.volatilidade * 3.0);
        System.out.println("Resultado do Stress Test: R$ " + String.format("%.2f", stress));
    }
}