public class ConsumidorUsina {

    // Usei o State porque o objeto muda seu comportamento conforme o estado atual,
    // cada estado tem regras e ações diferentes.
    public static void main(String[] args) {
        UsinaNuclear usina = new UsinaNuclear();

        DadosReator[] etapas = new DadosReator[] {
                new DadosReator(100.0, 2.0, 0.3, true, 0, false),
                new DadosReator(320.0, 3.0, 0.5, true, 0, false),
                new DadosReator(410.0, 3.5, 0.7, true, 40, false),
                new DadosReator(420.0, 4.0, 1.2, false, 50, false),
                new DadosReator(80.0, 1.0, 0.1, true, 0, true)
        };

        for (DadosReator dados : etapas) {
            System.out.println("\nEstado atual: " + usina.getNomeEstado());
            usina.atualizar(dados);
        }
    }
}