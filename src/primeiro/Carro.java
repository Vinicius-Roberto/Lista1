package primeiro;

public class Carro extends Veiculo{
    private int numPortas;
    private String tipoCombustivel;

    public Carro(int qtdeRodas, String modelo, String placa, String marca, int numPortas, String tipoCombustivel){
        super(qtdeRodas, modelo, placa, marca);
        this.numPortas = numPortas;
        this.tipoCombustivel = tipoCombustivel;

    }

    @Override
    public void exibirDetalhes(){
        System.out.println("Placa: "+ placa + " Modelo: " + modelo + " Marca: "+ marca +" Qtde de rodas: " + qtdeRodas + " número de portas: "+ numPortas + " Combustível: " + tipoCombustivel);
    }
}



