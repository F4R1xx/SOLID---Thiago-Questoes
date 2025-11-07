public class Main {
    public static void main(String[] args) {
        
    Repositorio repoConcreto = new SalvarEmArquivo(); // Nova linha
    RelatorioService service = new RelatorioService(repoConcreto);
    service.gerarRelatorio(); // Agora salva em arquivo, sem mudar o serviço!
    
    }
}