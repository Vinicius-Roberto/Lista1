package primeiro;

public class Moto extends Veiculo{
    private int cilindradas;
    private String cor;

    public Moto(int qtdeRodas, String modelo, String placa, String marca, int cilindradas, String cor){
        super(qtdeRodas, modelo, placa, marca);
        this.cilindradas = cilindradas;
        this.cor = cor;

    }

    @Override
    public void exibirDetalhes(){
        System.out.println(" Placa: "+ placa + " Modelo: " + modelo + " Marca: "+ marca +" Qtde de rodas: " + qtdeRodas + " Cor: " + cor + " Cilindradas: " + cilindradas);
    }
}



