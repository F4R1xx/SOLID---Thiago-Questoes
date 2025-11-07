public class Pato implements Voador, Nadador, Andador {
    @Override
    public void voar() {
        System.out.println("Pato voando...");
    }

    @Override
    public void nadar() {
        System.out.println("Pato nadando...");
    }

    @Override
    public void andar() {
        System.out.println("Pato andando...");
    }
}