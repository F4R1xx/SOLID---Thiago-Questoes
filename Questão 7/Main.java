public class Main {
    public static void main(String[] args) {

        Desenvolvedor dev = new Desenvolvedor();
        
        Funcionario f_dev = dev;
        f_dev.trabalhar();

        Programador p_dev = dev;
        p_dev.programar();
   
        MotoristaEntregador motorista = new MotoristaEntregador();
        
        Funcionario f_motorista = motorista;
        f_motorista.trabalhar();
        
        Motorista m_motorista = motorista;
        m_motorista.dirigir();
    }
}