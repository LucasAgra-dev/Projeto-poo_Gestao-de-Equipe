package times.jogadores;

public class EstatisticaJogador {
    private int partidas;
    private int gols;
    private int assistencias;
    private int cartoesAmarelos;
    private int cartoesVermelhos;
    private int minutosJogados;

    public EstatisticaJogador() {
        this(0, 0, 0, 0, 0, 0);
    }

    public EstatisticaJogador(int partidas, int gols, int assistencias, int cartoesAmarelos, int cartoesVermelhos, int minutosJogados) {
        carregarDados(partidas, gols, assistencias, cartoesAmarelos, cartoesVermelhos, minutosJogados);
    }

    public void carregarDados(int partidas, int gols, int assistencias, int cartoesAmarelos, int cartoesVermelhos, int minutosJogados) {
        this.partidas = partidas;
        this.gols = gols;
        this.assistencias = assistencias;
        this.cartoesAmarelos = cartoesAmarelos;
        this.cartoesVermelhos = cartoesVermelhos;
        this.minutosJogados = minutosJogados;
    }

    public int getPartidas() { return partidas; }
    public int getGols() { return gols; }
    public int getAssistencias() { return assistencias; }
    public int getCartoesAmarelos() { return cartoesAmarelos; }
    public int getCartoesVermelhos() { return cartoesVermelhos; }
    public int getMinutosJogados() { return minutosJogados; }

    public void adicionarPartidas(int qtd, int minutos) {
        if (qtd > 0) this.partidas += qtd;
        if (minutos > 0) this.minutosJogados += minutos;
    }

    public void adicionarGols(int qtd) {
        if (qtd > 0) this.gols += qtd;
    }

    public void adicionarAssistencias(int qtd) {
        if (qtd > 0) this.assistencias += qtd;
    }

    public void adicionarCartoesAmarelos(int qtd) {
        if (qtd > 0) this.cartoesAmarelos += qtd;
    }

    public void adicionarCartoesVermelhos(int qtd) {
        if (qtd > 0) this.cartoesVermelhos += qtd;
    }

    public double calcularMediaGolsPorJogo() {
        return partidas == 0 ? 0.0 : (double) gols / partidas;
    }

    public double calcularParticipacoesEmGols() {
        return gols + assistencias;
    }
}