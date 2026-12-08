public class ServicoRelatorio {
    private final RegistroDeVendas registro;

    public ServicoRelatorio(RegistroDeVendas registro) {
        this.registro = registro;
    }

    public void gerar(){
        Console.pausa(3000);
        Console.log("Relatorio: " + registro.resumo());
    }
}
