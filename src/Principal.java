
public class Principal {

    public static void main(String[] args) {
        FilaDePedidos fila = new FilaDePedidos();

        System.out.println("=== SISTEMA DE PEDIDOS DA LANCHONETE ===\n");

        // Clientes fazem pedidos
        fila.adicionarPedido(new Pedido(1, "João",  "X-Burguer + Suco",    18.50));
        fila.adicionarPedido(new Pedido(2, "Maria", "Batata + Refrigerante", 25.00));
        fila.adicionarPedido(new Pedido(3, "Pedro", "Hot Dog",              12.00));
        fila.adicionarPedido(new Pedido(4, "Ana",   "Combo Duplo",          30.00));

        System.out.println("\n--- Estado inicial da fila ---");
        fila.exibirFila();

        System.out.println("\n--- Próximo a ser atendido ---");
        System.out.println(fila.verProximoPedido());

        System.out.println("\n--- Atendendo pedidos ---");
        fila.atenderPedido(); // atende João
        fila.atenderPedido(); // atende Maria

        System.out.println("\n--- Fila após atender 2 pedidos ---");
        fila.exibirFila();

        System.out.println("\n--- Novo pedido chegou! ---");
        fila.adicionarPedido(new Pedido(5, "Carlos", "Sanduíche Natural", 15.00));

        System.out.println("\n--- Fila final ---");
        fila.exibirFila();
    }
    }

}
