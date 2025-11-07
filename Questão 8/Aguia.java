public class Aguia implements Voador, Andador {
    @Override
    public void voar() {
        System.out.println("Águia voando alto...");
    }

    @Override
    public void andar() {
        System.out.println("Águia andando...");
    }
}