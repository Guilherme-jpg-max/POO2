public final class Console {
    private  static final long INICIO = System.currentTimeMillis();

    private Console() {}

    public static synchronized void log(String mensagem){
        long ms = System.currentTimeMillis() - INICIO;
        System.out.printf("[%5d ms] [%-11s] %s%n", ms, Thread.currentThread().getName(), mensagem);
    }

    public static void pausa(long ms){
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
