public class Desenvolvedor implements Funcionario, Programador {

    @Override
    public void trabalhar() {
        System.out.println("Trabalhando (codificando)...");
    }

    @Override
    public void programar() {
        System.out.println("Programando em Java...");
    }
    
}