package quinto;

import java.util.ArrayList;
import java.util.List;

public class CarteiraInvestimentos {
    private List<Investimento> investimentos;

    public CarteiraInvestimentos() {
        investimentos = new ArrayList<>();
    }

    public void adicionarInvestimento(Investimento i) {
        investimentos.add(i);
    }

    public void listarInvestimentos() {
        for (Investimento i : investimentos) {
            i.exibirDetalhes();
        }
    }

    public void listarInvestimentosParaRevisao() {
        for (Investimento i : investimentos) {
            if (i.precisaRevisao()) {
                i.exibirDetalhes();
            }
        }
    }

    public double calcularRetornoTotal() {
        double total = 0;
        for (Investimento i : investimentos) {
            total += i.calcularRetorno();
        }
        return total;
    }
}
