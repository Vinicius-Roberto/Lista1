package primeiro;

public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro(4, "Onix", "000i00", "Chevrolet", 4, "gasolina");
        Moto moto = new Moto(3, "CB300", "111i111", "Honda", 300, "azul");
        carro.exibirDetalhes();
        moto.exibirDetalhes();
    }

}
