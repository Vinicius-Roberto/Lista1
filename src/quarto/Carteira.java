package quarto;

import java.util.ArrayList;
import java.util.List;

public class Carteira {
    private List<transacao> transacoes;

    public Carteira() {
        transacoes = new ArrayList<>();
    }

    public void adicionarTransacao(transacao t) {
        transacoes.add(t);
    }

    public double calcularSaldo() {
        double saldo = 0;
        for (transacao t : transacoes) {
            if (t instanceof Receita) {
                saldo += t.getValor();
            } else if (t instanceof Despesa) {
                saldo -= t.getValor();
            }
        }
        return saldo;
    }

    public void listarTransacoes() {
        for (transacao t : transacoes) {
            t.exibirDetalhes();
        }
    }

    public void listarTransacoesParaRevisao() {
        for (transacao t : transacoes) {
            if (t.precisaRevisao()) {
                t.exibirDetalhes();
            }
        }
    }
}