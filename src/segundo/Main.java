package segundo;

public class Main {
    public static void main(String[] args) {
        Computador computador = new Computador(1000, 32, "640", "Dell", "RTX-440","500");
        Smartphone smartphone = new Smartphone(250, 8, "flip", "Samsung", 35, 5000);

        computador.exibirFicha();
        smartphone.exibirFicha();
    }

}
