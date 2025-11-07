public class Main {
    public static void main(String[] args) {
    
    LeitorDeDados leitor = new LeitorBancoDeDados(); 
    
    Processador p = new Processador(leitor);
    p.processar(); 
}
}