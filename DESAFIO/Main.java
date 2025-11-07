import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class SistemaPedidos {

    public static class Cliente {
        public int id;
        public String nome;

        public Cliente(int id, String nome) {
            this.id = id;
            this.nome = nome;
        }

        public String getNome() {
            return nome;
        }
    }

    public static class ItemPedido {
        public String nome;
        public double preco;

        public ItemPedido(String nome, double preco) {
            this.nome = nome;
            this.preco = preco;
        }

        public double getPreco() {
            return preco;
        }
    }

    public static class Pedido {
        public int id;
        public Cliente cliente;
        private List<ItemPedido> itens;

        public Pedido(int id, Cliente cliente) {
            this.id = id;
            this.cliente = cliente;
            this.itens = new ArrayList<>();
        }

        public void adicionarItem(ItemPedido item) {
            this.itens.add(item);
        }

        public Cliente getCliente() {
            return cliente;
        }

        public double getValorTotal() {
            return itens.stream().mapToDouble(ItemPedido::getPreco).sum();
        }
    }

    public interface RepositorioCliente {
        void salvar(Cliente cliente);
    }

    public interface RepositorioPedido {
        void salvar(Pedido pedido);
    }

    public interface EstrategiaDesconto {
        double calcularDesconto(Pedido pedido);
    }

    public interface MetodoPagamento {
        boolean processarPagamento(double valor);
    }

    public static class RepositorioClienteEmMemoria implements RepositorioCliente {
        private Map<Integer, Cliente> clientes = new HashMap<>();

        @Override
        public void salvar(Cliente cliente) {
            clientes.put(cliente.id, cliente);
        }
    }

    public static class RepositorioPedidoEmMemoria implements RepositorioPedido {
        private Map<Integer, Pedido> pedidos = new HashMap<>();

        @Override
        public void salvar(Pedido pedido) {
            pedidos.put(pedido.id, pedido);
        }
    }

    public static class SemDesconto implements EstrategiaDesconto {
        @Override
        public double calcularDesconto(Pedido pedido) {
            return 0.0;
        }
    }

    public static class DescontoClienteVip implements EstrategiaDesconto {
        @Override
        public double calcularDesconto(Pedido pedido) {
            return pedido.getValorTotal() * 0.10;
        }
    }

    public static class PagamentoCartaoDeCredito implements MetodoPagamento {
        @Override
        public boolean processarPagamento(double valor) {
            System.out.printf("Processando R$ %.2f via Cartão de Crédito...%n", valor);
            System.out.println("Pagamento Aprovado.");
            return true;
        }
    }

    public static class PagamentoPix implements MetodoPagamento {
        @Override
        public boolean processarPagamento(double valor) {
            System.out.printf("Processando R$ %.2f via PIX...%n", valor);
            System.out.println("Pagamento Aprovado.");
            return true;
        }
    }
    
    public static class ProcessadorPedido {
        private final RepositorioCliente repoCliente;
        private final RepositorioPedido repoPedido;
        private final EstrategiaDesconto estrategiaDesconto;
        private final MetodoPagamento metodoPagamento;

        public ProcessadorPedido(
            RepositorioCliente repoCliente,
            RepositorioPedido repoPedido,
            EstrategiaDesconto estrategiaDesconto,
            MetodoPagamento metodoPagamento
        ) {
            this.repoCliente = repoCliente;
            this.repoPedido = repoPedido;
            this.estrategiaDesconto = estrategiaDesconto;
            this.metodoPagamento = metodoPagamento;
        }

        public void processar(Pedido pedido) {
            System.out.printf("%nProcessando Pedido ID %d para '%s'...%n", pedido.id, pedido.getCliente().getNome());

            double valorOriginal = pedido.getValorTotal();
            System.out.printf("Valor original: R$ %.2f%n", valorOriginal);

            double valorDesconto = estrategiaDesconto.calcularDesconto(pedido);
            double valorFinal = valorOriginal - valorDesconto;

            System.out.printf("Valor final após desconto: R$ %.2f%n", valorFinal);

            if (metodoPagamento.processarPagamento(valorFinal)) {
                repoCliente.salvar(pedido.getCliente());
                repoPedido.salvar(pedido);
                System.out.printf("Pedido ID %d finalizado com sucesso!%n", pedido.id);
            } else {
                System.out.printf("Falha no pagamento do Pedido ID %d.%n", pedido.id);
            }
        }
    }
    
    public static void main(String[] args) {

        RepositorioCliente repoClientes = new RepositorioClienteEmMemoria();
        RepositorioPedido repoPedidos = new RepositorioPedidoEmMemoria();

        Cliente clienteVip = new Cliente(1, "Ana (VIP)");
        Pedido pedidoAna = new Pedido(101, clienteVip);
        pedidoAna.adicionarItem(new ItemPedido("Laptop", 5000.0));
        pedidoAna.adicionarItem(new ItemPedido("Mouse", 150.0));
        
        Cliente clienteRegular = new Cliente(2, "Bruno (Regular)");
        Pedido pedidoBruno = new Pedido(102, clienteRegular);
        pedidoBruno.adicionarItem(new ItemPedido("Teclado", 300.0));

        ProcessadorPedido processadorVip = new ProcessadorPedido(
            repoClientes,
            repoPedidos,
            new DescontoClienteVip(),
            new PagamentoCartaoDeCredito()
        );
        processadorVip.processar(pedidoAna);

        ProcessadorPedido processadorRegular = new ProcessadorPedido(
            repoClientes,
            repoPedidos,
            new SemDesconto(),
            new PagamentoPix()
        );
        processadorRegular.processar(pedidoBruno);
    }
}