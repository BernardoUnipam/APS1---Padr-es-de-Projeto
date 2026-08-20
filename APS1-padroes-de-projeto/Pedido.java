// Modelo simples de Pedido para simulação
public class Pedido {
    private String id;
    private double distanciaKm;

    public Pedido(String id, double distanciaKm) {
        this.id = id;
        this.distanciaKm = distanciaKm;
    }

    public String getId() { return id; }
    public double getDistanciaKm() { return distanciaKm; }
}




