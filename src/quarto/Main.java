package quarto;

public class Main {
    public static void main(String[] args) {
        Carteira carteira = new Carteira();

        transacao t1 = new Receita("Salário", 5000, "Empresa", false);
        transacao t2 = new Despesa("Aluguel", 1500, "Moradia", false);
        transacao t3 = new Despesa("Supermercado", 400, "Alimentação", true);

        carteira.adicionarTransacao(t1);
        carteira.adicionarTransacao(t2);
        carteira.adicionarTransacao(t3);

        System.out.println("=== Todas as transações ===");
        carteira.listarTransacoes();

        System.out.println("\n=== Transações para revisão ===");
        carteira.listarTransacoesParaRevisao();

        System.out.println("\nSaldo atual: " + carteira.calcularSaldo());
    }
}
