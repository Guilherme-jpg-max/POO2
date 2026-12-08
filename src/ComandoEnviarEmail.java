public class ComandoEnviarEmail implements Comando {
    private final ServicoEmail servico;
    private final Pedido pedido;

    public ComandoEnviarEmail(ServicoEmail servico, Pedido pedido){
        this.servico = servico;
        this.pedido = pedido;
    }

    @Override 
    public String getNome(){
        return "EnviarEmail #" + pedido.getNumero();
    }

    @Override
    public void executar(){
        servico.enviarConfirmacao(pedido);
    }
}
