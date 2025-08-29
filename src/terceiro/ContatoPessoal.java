package terceiro;

public class ContatoPessoal implements Contato {
    private String nome;
    private String telefone;
    private String email;
    private String aniversario;

    public ContatoPessoal(String nome, String telefone, String email, String aniversario) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.aniversario = aniversario;

    }
    public void exibirDetalhes() {
        System.out.println("Contato Pessoal - Nome: " + nome +
                           " | Telefone: " + telefone +
                           " | Email: " + email +
                           " | Aniversário: " + aniversario);
    }
}
