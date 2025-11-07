public class Processador {
    
    // 1. Depende da ABSTRAÇÃO
    private final LeitorDeDados leitor;

    // 2. Recebe a dependência no construtor (Injeção)
    public Processador(LeitorDeDados leitor) {
        this.leitor = leitor;
    }

    public void processar() {
        // 3. Usa o contrato, sem saber a implementação
        String dados = leitor.ler();
        System.out.println("Processando: " + dados);
    }
}