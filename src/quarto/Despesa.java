package quarto;

public class Despesa implements transacao{
 private String descricao;
    private double valor;
    private String categoria;
    private boolean revisao;

    public Despesa(String descricao, double valor, String categoria, boolean revisao) {
        this.descricao = descricao;
        this.valor = valor;
        this.categoria = categoria;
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
        System.out.println("Despesa - Descrição: " + descricao + 
                           " | Valor: " + valor +
                           " | Categoria: " + categoria +
                           " | Precisa revisão? " + revisao);
    }
}
