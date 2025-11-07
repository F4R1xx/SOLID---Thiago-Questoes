public class Main {
    public static void main(String[] args) {
        
        Cachorro bob = new Cachorro();
        bob.andar();
        bob.nadar();

        Pato donald = new Pato();
        donald.andar();
        donald.nadar();
        donald.voar();

        Voador v = donald;
        v.voar();
        
    }
}