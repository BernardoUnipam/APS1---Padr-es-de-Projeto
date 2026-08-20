// 1. Interface do Padrão Strategy
// Define o metodo para todos os algoritmos de cálculo de frete
public interface ICalcularFreteStrategy {
    double calcular(double distancia);
}