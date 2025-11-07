public class MotoristaEntregador implements Funcionario, Motorista {
    
    @Override
    public void trabalhar() {
        System.out.println("Trabalhando (fazendo entregas)...");
    }

    @Override
    public void dirigir() {
        System.out.println("Dirigindo o caminhão...");
    }
}