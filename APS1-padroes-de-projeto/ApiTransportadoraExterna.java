// API externa contratada (Possui métodos e unidades incompatíveis)
public class ApiTransportadoraExterna {
    public void shipPackage(String trackingId, double distanceMiles) {
        System.out.println("API Externa: Enviando pacote " + trackingId + 
                           " com distância de " + distanceMiles + " milhas.");
    }
}