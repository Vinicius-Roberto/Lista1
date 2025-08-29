package terceiro;

public class ContatoProfissional implements Contato {
    private String nome;
    private String telefone;
    private String email;
    private String empresa;
    private String cargo;

    public ContatoProfissional(String nome, String telefone, String email, String empresa, String cargo) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.empresa = empresa;
        this.cargo = cargo;
    }
    public void exibirDetalhes() {
        System.out.println("Contato Profissional - Nome: " + nome +
                           " | Telefone: " + telefone +
                           " | Email: " + email +
                           " | Empresa: " + empresa +
                           " | Cargo: " + cargo);
    }
}
