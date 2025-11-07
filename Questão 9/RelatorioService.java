public class RelatorioService {

    // 1. Depende da ABSTRAÇÃO, não da classe concreta
    private final Repositorio repositorio;

    // 2. A dependência é INJETADA (recebida) no construtor
    public RelatorioService(Repositorio repositorio) {
        this.repositorio = repositorio;
    }

    public void gerarRelatorio() {
        // 3. Usa o contrato, sem saber quem é a implementação
        repositorio.salvar("Relatório de vendas");
    }
}