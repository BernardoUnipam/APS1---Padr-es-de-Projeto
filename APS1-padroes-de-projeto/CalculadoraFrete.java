// 5. Contexto: Calculadora que utiliza a Estratégia
// Padrão Strategy: Substitui o acoplamento dos 'if/else' da versão antiga
// permitindo alterar o algoritmo de cálculo 
public class CalculadoraFrete {
    private ICalcularFreteStrategy estrategia;

    public CalculadoraFrete(ICalcularFreteStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public void setEstrategia(ICalcularFreteStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular(double distancia) {
        if (this.estrategia == null) {
            throw new IllegalStateException("Nenhuma estratégia de frete foi definida.");
        }
        return this.estrategia.calcular(distancia);
    }
}