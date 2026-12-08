public class PainelDeStatus implements ObservadorDeComandos {
    @Override 
    public void aoIniciar(Comando comando){
        Console.log("[PAINEL] INICIOU " + comando.getNome());
    }

    @Override 
    public void aoConcluir(Comando comando, long duracaoMS){
        Console.log("[PAINEL] CONCLUIU " + comando.getNome() + " em " + duracaoMS + "ms");
    }

    @Override 
    public void aoFalhar(Comando comando, Exception erro){
        Console.log("[PAINEL] FALHOU " + comando.getNome() + " -> " + erro.getMessage());
    }
}
