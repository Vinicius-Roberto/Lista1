package primeiro;

public abstract class Veiculo {
    protected int qtdeRodas;
    protected String marca;
    protected String modelo;
    protected String placa;

    public Veiculo(int qtdeRodas, String modelo, String placa, String marca){
        this.modelo = modelo;
        this.qtdeRodas = qtdeRodas;
        this.placa = placa;
        this.marca = marca;
    }

    public void exibirDetalhes(){
        System.out.println("Placa: "+ placa + "Modelo: " + modelo + "Marca: "+ marca +"Qtde de rodas: " + qtdeRodas);
    }

}
