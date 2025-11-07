public class SalvarEmArquivo implements Repositorio {
    @Override
    public void salvar(String dados) {
        System.out.println("Salvando em arquivo .txt: " + dados);
    }
}