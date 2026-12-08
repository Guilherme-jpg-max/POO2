import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;

public class ProcessadorDeComandos {

    private static final Comando FIM = new Comando() {
        public String getNome() { return "FIM"; }
        public void executar() { }
    };

    private final BlockingQueue<Comando> fila = new LinkedBlockingQueue<>();
    private final List<ObservadorDeComandos> observadores = new CopyOnWriteArrayList<>();
    private final Thread trabalhador = new Thread(this::processar, "trabalhador");

    public void adicionarObservador(ObservadorDeComandos o) {
        observadores.add(o);
    }

    public void removerObservador(ObservadorDeComandos o) {
        observadores.remove(o);
    }

    public void enfileirar(Comando comando) {
        fila.add(comando);
        Console.log("Enfileirado: " + comando.getNome() + " (fila: " + fila.size() + ")");
    }

    public void iniciar() {
        trabalhador.start();
    }

    public void encerrar() {
        fila.add(FIM);
    }

    public void aguardarTermino() throws InterruptedException {
        trabalhador.join();
    }

    private void processar() {
        Console.log("Thread trabalhadora iniciada, aguardando comandos");
        try {
            while (true) {
                Comando comando = fila.take();
                if (comando == FIM) {
                    break;
                }
                notificarInicio(comando);
                long inicio = System.currentTimeMillis();
                try {
                    comando.executar();
                    notificarConclusao(comando, System.currentTimeMillis() - inicio);
                } catch (Exception erro) {
                    notificarFalha(comando, erro);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Console.log("Thread trabalhadora encerrada");
    }

    private void notificarInicio(Comando c) {
        for (ObservadorDeComandos o : observadores) o.aoIniciar(c);
    }

    private void notificarConclusao(Comando c, long ms) {
        for (ObservadorDeComandos o : observadores) o.aoConcluir(c, ms);
    }

    private void notificarFalha(Comando c, Exception e) {
        for (ObservadorDeComandos o : observadores) o.aoFalhar(c, e);
    }
}