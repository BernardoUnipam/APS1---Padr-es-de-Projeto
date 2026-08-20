// Implementação do Padrão Singleton
public class ConfiguracaoAplicacao {
    // Instância única mantida de forma estática
    private static ConfiguracaoAplicacao instancia;
    
    private String ambiente;
    private String versao;

    // Construtor privado impede que a classe seja instanciada com 'new' fora dela
    private ConfiguracaoAplicacao() {
        this.ambiente = "PRODUCAO";
        this.versao = "1.0.0";
    }

    // Ponto global de acesso à instância
    public static synchronized ConfiguracaoAplicacao getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracaoAplicacao();
        }
        return instancia;
    }

    public String getAmbiente() { return ambiente; }
    public String getVersao() { return versao; }
}