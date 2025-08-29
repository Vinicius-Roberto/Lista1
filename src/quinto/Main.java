package quinto;

public class Main {
    public static void main(String[] args) {
        CarteiraInvestimentos carteira = new CarteiraInvestimentos();

        Investimento i1 = new Poupanca("Poupança Banco X", 10000, false, 5);
        Investimento i2 = new Acao("Ação Empresa Y", 5000, true, 12);

        carteira.adicionarInvestimento(i1);
        carteira.adicionarInvestimento(i2);

        System.out.println("=== Todos os investimentos ===");
        carteira.listarInvestimentos();

        System.out.println("\n=== Investimentos para revisão ===");
        carteira.listarInvestimentosParaRevisao();

        System.out.println("\nRetorno total: " + carteira.calcularRetornoTotal());
    }
}
