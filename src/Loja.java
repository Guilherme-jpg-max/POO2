public class Loja {
    public static void main(String[] args) throws InterruptedException{
        RegistroDeVendas registro = new RegistroDeVendas();
        ServicoFiscal fiscal = new ServicoFiscal();
        ServicoEmail email = new ServicoEmail();
        ServicoRelatorio relatorio= new ServicoRelatorio(registro);

        ProcessadorDeComandos processador = new ProcessadorDeComandos();
        PainelDeStatus painel = new PainelDeStatus();
        ContadorDeProcessados contador = new ContadorDeProcessados();
        processador.adicionarObservador(painel);
        processador.adicionarObservador(contador);
        processador.iniciar();

        Pedido p1 = new Pedido(1, "Ana", "ana@email.com", 150.00);
        registro.registrar(p1);
        Console.log("Atendente registrou o pedido #1");
        processador.enfileirar(new ComandoEmitirNota(fiscal, p1));
        processador.enfileirar(new ComandoEnviarEmail(email, p1));
        processador.enfileirar(new ComandoGerarRelatorio(relatorio));

        Console.pausa(1000);
        Pedido p2 = new Pedido(2, "Bruno", "bruno@email.com", 89.90);
        registro.registrar(p2);
        Console.log("Atendente registrou o pedido #2 (sem esperar o relatório)");
        processador.enfileirar(new ComandoEmitirNota(fiscal, p2));
        processador.enfileirar(new ComandoEnviarEmail(email, p2));
        Console.pausa(1000);
        Pedido p3 = new Pedido(3, "Carla", "carla.email.com", 240.50);
        registro.registrar(p3);
        Console.log("Atendente registrou o pedido #3");
        processador.enfileirar(new ComandoEmitirNota(fiscal, p3));
        processador.enfileirar(new ComandoEnviarEmail(email, p3));
        Console.log("Atendente consulta o contador: "
        + contador.getSucessos() + " concluído(s) até agora");


        processador.enfileirar(new ComandoGerarRelatorio(relatorio));
        processador.encerrar();
        Console.log("Atendente encerrou o expediente; aguardando a fila esvaziar");

        processador.aguardarTermino();
        Console.log("FIM: " + contador.getSucessos() + " comando(s) concluído(s), "
        + contador.getFalhas() + " falha(s). " + registro.resumo());

    }
}
