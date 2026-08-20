// Padrão Adapter: Adapta a API Externa para a interface Transportadora do sistema
public class TransportadoraAdapter implements ITransportadora {
    private ApiTransportadoraExterna apiExterna;

    public TransportadoraAdapter(ApiTransportadoraExterna apiExterna) {
        this.apiExterna = apiExterna;
    }

    @Override
    public void enviarPedido(Pedido pedido) {
        // Conversão de Quilômetros para Milhas (1 Km ≈ 0.621371 Milhas)
        double distanciaMilhas = pedido.getDistanciaKm() * 0.621371;

        // Tradução da chamada do sistema para o método que a API externa entende
        this.apiExterna.shipPackage(pedido.getId(), distanciaMilhas);
    }
}