public class Pedido {
    private int numeroPedido;
    private String nomeCliente;
    private String descricaoPedido;
    private double valorTotal;
    private String status; // "AGUARDANDO", "EM_PREPARO", "PRONTO"

    // Construtor — cria um pedido novo
    public Pedido(int numeroPedido, String nomeCliente, String descricaoPedido, double valorTotal) {
        this.numeroPedido   = numeroPedido;
        this.nomeCliente    = nomeCliente;
        this.descricaoPedido = descricaoPedido;
        this.valorTotal     = valorTotal;
        this.status         = "AGUARDANDO"; // começa aguardando
    }

    // Getters e Setters
    public int getNumeroPedido()          { return numeroPedido; }
    public String getNomeCliente()        { return nomeCliente; }
    public String getDescricaoPedido()    { return descricaoPedido; }
    public double getValorTotal()         { return valorTotal; }
    public String getStatus()             { return status; }
    public void setStatus(String status)  { this.status = status; }

    // Para imprimir o pedido de forma legível
    @Override
    public String toString() {
        return "Pedido #" + numeroPedido +
                " | Cliente: " + nomeCliente +
                " | Pedido: " + descricaoPedido +
                " | Valor: R$" + valorTotal +
                " | Status: " + status;
    }
}
