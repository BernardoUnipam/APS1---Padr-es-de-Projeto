public class Main {
    public static void main(String[] args) {
        // 1. Uso do Singleton Configuração Única
        ConfiguracaoAplicacao config = ConfiguracaoAplicacao.getInstancia();
        System.out.println("Sistema rodando em modo: " + config.getAmbiente());

        // 2. Uso do Strategy Cálculo de Frete
        Pedido pedido = new Pedido("PED-1001", 100.0); // 100 Km
        CalculadoraFrete calculadora = new CalculadoraFrete(new FreteNormal());
        
        double valorFrete = calculadora.calcular(pedido.getDistanciaKm());
        System.out.println("Valor do Frete (Normal): R$ " + valorFrete);

        // Alternando a estratégia de frete 
        calculadora.setEstrategia(new FreteExpresso());
        System.out.println("Valor do Frete (Expresso): R$ " + calculadora.calcular(pedido.getDistanciaKm()));

        // 3. Uso do Adapter 
        ApiTransportadoraExterna apiExterna = new ApiTransportadoraExterna();
        ITransportadora transportadora = new TransportadoraAdapter(apiExterna);
        
        // Chamada padronizada 
        transportadora.enviarPedido(pedido);
    }
}