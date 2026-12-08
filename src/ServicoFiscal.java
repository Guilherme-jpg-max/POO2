public class ServicoFiscal {
    public void emitirNota(Pedido pedido){
        Console.pausa(300);
        Console.log(String.format(" NF-e emitada para o pedido #%d (R$ %.2f)", pedido.getNumero(), pedido.getValor()));
    }
}
