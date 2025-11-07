public class Cachorro implements Nadador, Andador {

    @Override
    public void nadar() {
        System.out.println("Cachorro nadando...");
    }

    @Override
    public void andar() {
        System.out.println("Cachorro andando...");
    }
}