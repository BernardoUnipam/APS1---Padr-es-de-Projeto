// 4. Implementação Concreta: Frete Grátis
public class FreteGratis implements ICalcularFreteStrategy {
    @Override
    public double calcular(double distancia) {
        return 0.0; // Regra original de frete grátis
    }
}
