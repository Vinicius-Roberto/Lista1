package segundo;

public class Computador extends Dispositivo{

    private String GPU;
    private String fonte;

    public Computador(int qtdeArmazenamento, int memoriaRam, String modelo, String marca, String GPU, String fonte){
        super(qtdeArmazenamento, memoriaRam, modelo, marca);
        this.GPU = GPU;
        this.fonte = fonte;
    }

    @Override
    public void exibirFicha(){
        System.out.println("Armazenamento: " + qtdeArmazenamento + " | RAM: " + memoriaRam + " | Modelo: " + modelo + " | Marca: " + marca + " | GPU: " + GPU + " | Fonte: " + fonte);
    }
}
