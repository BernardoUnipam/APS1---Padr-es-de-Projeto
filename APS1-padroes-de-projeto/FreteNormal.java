// 2. Implementação Concreta: Frete Normal
public class FreteNormal implements ICalcularFreteStrategy {
    @Override
    public double calcular(double distancia) {
        return distancia * 0.5; // Regra original de frete normal
    }
}