package segundo;

public class Smartphone extends Dispositivo{
    private int camera;
    private int bateria;

    public Smartphone(int qtdeArmazenamento, int memoriaRam, String modelo, String marca, int camera, int bateria){
        super(qtdeArmazenamento, memoriaRam, modelo, marca);
        this.camera = camera;
        this.bateria = bateria;
    }

    @Override
    public void exibirFicha(){
        System.out.println("Armazenamento: " + qtdeArmazenamento + "| RAM: " + memoriaRam + " | Modelo: " + modelo + " | Camera: " + camera + " | bateria: " + bateria);
    }
}
