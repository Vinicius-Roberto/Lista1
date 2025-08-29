package terceiro;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        List<Contato> contatos = new ArrayList<>();

        Contato c1 = new ContatoPessoal("Ana", "9999-9999", "ana@email.com", "10/10/2000");
        Contato c2 = new ContatoProfissional("Carlos", "8888-8888", "carlos@empresa.com", "TechCorp", "Desenvolvedor");

        contatos.add(c1);
        contatos.add(c2);

        c1.exibirDetalhes();
        c2.exibirDetalhes();
    }
}

