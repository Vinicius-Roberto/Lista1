package segundo;

public abstract class Dispositivo {
    protected int qtdeArmazenamento;
    protected int memoriaRam;
    protected String modelo;
    protected String marca;

    public Dispositivo(int qtdeArmazenamento, int memoriaRam, String modelo, String marca){
        this.qtdeArmazenamento = qtdeArmazenamento;
        this.memoriaRam = memoriaRam;
        this.modelo = modelo;
        this.marca =marca;
    }

    public void exibirFicha(){
        System.out.println("Marca: " + marca + " Modelo: " + modelo + " Armazenamento: " + qtdeArmazenamento + " Memória Ram: " + memoriaRam);
    }
}
