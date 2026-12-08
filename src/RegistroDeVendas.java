public class RegistroDeVendas {
    private int quantidadeDePedidos = 0;
    private double totalFaturado = 0.0;

    public synchronized void registrar(Pedido pedido) {
        quantidadeDePedidos++;
        totalFaturado += pedido.getValor();
    }

    public synchronized String resumo(){
        return String.format("%d pedidos, total R$ %.2f", quantidadeDePedidos, totalFaturado);
    }
}
