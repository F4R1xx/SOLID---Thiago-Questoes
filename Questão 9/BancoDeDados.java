public class BancoDeDados implements Repositorio {
    
    @Override
    public void salvar(String dados) {
        System.out.println("Salvando no banco: " + dados);
    }
}