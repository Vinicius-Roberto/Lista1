package quinto;

public class Poupanca extends InvestimentoBase{
     private double taxaAnual; // em %

    public Poupanca(String nome, double valorAplicado, boolean revisao, double taxaAnual) {
        super(nome, valorAplicado, revisao);
        this.taxaAnual = taxaAnual;
    }

    @Override
    public double calcularRetorno() {
        return valorAplicado * (taxaAnual / 100);
    }

}
