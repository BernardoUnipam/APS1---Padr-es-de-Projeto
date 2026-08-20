// 3. Implementação Concreta: Frete Expresso
public class FreteExpresso implements ICalcularFreteStrategy {
    @Override
    public double calcular(double distancia) {
        return distancia * 1.2; // Regra original de frete expresso
    }
}
