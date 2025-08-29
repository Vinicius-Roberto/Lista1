package quinto;

public interface Investimento {
    String getNome();
    double getValorAplicado();
    boolean precisaRevisao();
    double calcularRetorno();
    void exibirDetalhes();
}
