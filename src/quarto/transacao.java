package quarto;

public interface transacao {

    double getValor();
    String getDescricao();
    boolean precisaRevisao();
    void exibirDetalhes();

}
