public class FiladePedidos {
    // Nó interno — cada "caixinha" da fila que guarda um pedido
    // e aponta para o próximo
    private static class No {
        Pedido pedido;
        No proximo;

        No(Pedido pedido) {
            this.pedido  = pedido;
            this.proximo = null;
        }
    }

    private No frente; // primeiro da fila (será atendido primeiro)
    private No fim;    // último da fila (onde entra novo pedido)
    private int tamanho;

    public FilaDePedidos() {
        this.frente   = null;
        this.fim      = null;
        this.tamanho  = 0;
    }

    // Verifica se a fila está vazia
    public boolean estaVazia() {
        return frente == null;
    }

    // Adiciona pedido no FIM da fila (enqueue)
    public void adicionarPedido(Pedido pedido) {
        No novoNo = new No(pedido);
        if (estaVazia()) {
            frente = novoNo;
            fim    = novoNo;
        } else {
            fim.proximo = novoNo; // o último aponta para o novo
            fim = novoNo;         // o novo vira o último
        }
        tamanho++;
        System.out.println("✅ Pedido adicionado: " + pedido);
    }

    // Remove e retorna o pedido da FRENTE da fila (dequeue)
    public Pedido atenderPedido() {
        if (estaVazia()) {
            System.out.println("⚠️ Nenhum pedido na fila!");
            return null;
        }
        Pedido pedidoAtendido = frente.pedido;
        frente = frente.proximo; // avança a frente
        if (frente == null) {
            fim = null; // fila ficou vazia
        }
        tamanho--;
        pedidoAtendido.setStatus("PRONTO");
        System.out.println("🍔 Atendendo: " + pedidoAtendido);
        return pedidoAtendido;
    }

    // Mostra quem está na frente sem remover (peek)
    public Pedido verProximoPedido() {
        if (estaVazia()) {
            System.out.println("⚠️ Fila vazia!");
            return null;
        }
        return frente.pedido;
    }

    // Mostra todos os pedidos na fila
    public void exibirFila() {
        if (estaVazia()) {
            System.out.println("📋 Fila vazia.");
            return;
        }
        System.out.println("📋 Fila de pedidos (" + tamanho + " pedido(s)):");
        No atual = frente;
        int posicao = 1;
        while (atual != null) {
            System.out.println("  " + posicao + ". " + atual.pedido);
            atual = atual.proximo;
            posicao++;
        }
    }

    public int getTamanho() { return tamanho; }
}
