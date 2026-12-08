public interface ObservadorDeComandos {
    void aoIniciar (Comando comando);
    void aoConcluir(Comando comando, long duracaoMs);
    void aoFalhar(Comando comando, Exception erro);
}
