package quinto;

public abstract class InvestimentoBase implements Investimento{
    protected String nome;
    protected double valorAplicado;
    protected boolean revisao;

    public InvestimentoBase(String nome, double valorAplicado, boolean revisao) {
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.revisao = revisao;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public double getValorAplicado() {
        return valorAplicado;
    }

    @Override
    public boolean precisaRevisao() {
        return revisao;
    }

    // Método abstrato para cálculo de retorno específico de cada tipo
    public abstract double calcularRetorno();

    // exibirDetalhes também pode ser abstrato ou com base comum
    @Override
    public void exibirDetalhes() {
        System.out.println("Investimento: " + nome + 
                           " | Valor Aplicado: " + valorAplicado +
                           " | Precisa revisão? " + revisao +
                           " | Retorno: " + calcularRetorno());
    }
}
