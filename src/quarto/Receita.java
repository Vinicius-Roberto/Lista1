package quarto;

public class Receita implements transacao{
private String descricao;
    private double valor;
    private String fonte;
    private boolean revisao;

    public Receita(String descricao, double valor, String fonte, boolean revisao) {
        this.descricao = descricao;
        this.valor = valor;
        this.fonte = fonte;
        this.revisao = revisao;
    }

    @Override
    public double getValor() {
        return valor;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public boolean precisaRevisao() {
        return revisao;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Receita - Descrição: " + descricao +
                           " | Valor: " + valor +
                           " | Fonte: " + fonte +
                           " | Precisa revisão? " + revisao);
    }
}
