public class ServicoEmail {
    public void enviarConfirmacao(Pedido pedido){
        Console.pausa(200);
        if (!pedido.getEmail().contains("@")) {
            throw new IllegalArgumentException("Email inválido: " + pedido.getEmail());
        }
        Console.log("E-mail enviado para " + pedido.getEmail());
    }
}
