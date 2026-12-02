package times.interfaces;

public interface IEstatistico {
    void registrarPartidas(int qtdPartidas, int minutosTotais);
    void registrarGols(int quantidade);
    void registrarAssistencias(int quantidade);
    void registrarCartoesAmarelos(int quantidade);
    void registrarCartoesVermelhos(int quantidade);
    void exibirRelatorioEstatistico();
}