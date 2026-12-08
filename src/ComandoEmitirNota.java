public class ComandoEmitirNota implements Comando {
    private final ServicoFiscal servico;
    private final Pedido pedido;

    public ComandoEmitirNota(ServicoFiscal servico, Pedido pedido){
        this.servico = servico;
        this.pedido = pedido;
    }

    @Override
    public String getNome(){
        return "Emitirnota #" + pedido.getNumero();
    }

    @Override 
    public void executar(){
        servico.emitirNota(pedido);
    }
}
