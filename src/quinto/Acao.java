package quinto;

public class Acao extends InvestimentoBase{
    private double retornoPercentual; // retorno atual em %

    public Acao(String nome, double valorAplicado, boolean revisao, double retornoPercentual) {
        super(nome, valorAplicado, revisao);
        this.retornoPercentual = retornoPercentual;
    }

    @Override
    public double calcularRetorno() {
        return valorAplicado * (retornoPercentual / 100);

    }
}
