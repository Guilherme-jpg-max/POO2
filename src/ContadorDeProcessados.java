import java.util.concurrent.atomic.AtomicInteger;

public class ContadorDeProcessados implements ObservadorDeComandos{
    private final AtomicInteger sucessos = new AtomicInteger();
    private final AtomicInteger falhas = new AtomicInteger();

    @Override 
    public void aoIniciar(Comando comando){
        // observador não de reação ao iniciar
    }

    @Override 
    public void aoConcluir(Comando comando, long durancaoMs){
        sucessos.incrementAndGet();
    }

    @Override 
    public void aoFalhar(Comando comando, Exception erro){
        falhas.incrementAndGet();
    }

    public int getSucessos(){ return sucessos.get();}
    public int getFalhas(){ return falhas.get();}

}