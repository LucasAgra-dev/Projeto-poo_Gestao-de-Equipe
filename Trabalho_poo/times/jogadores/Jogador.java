package times.jogadores;

import times.Membro;
import times.interfaces.IEstatistico;

public class Jogador extends Membro implements IEstatistico {
    private int numeroCamisa;
    private String posicao;
    private EstatisticaJogador estatisticas;

    public Jogador(int id, String nome, int idade, double salarioBase, int numeroCamisa, String posicao) {
        super(id, nome, idade, salarioBase);
        this.numeroCamisa = numeroCamisa;
        this.posicao = posicao;
        this.estatisticas = new EstatisticaJogador();
    }

    public int getNumeroCamisa() { return numeroCamisa; }
    public void setNumeroCamisa(int numeroCamisa) { this.numeroCamisa = numeroCamisa; }
    public String getPosicao() { return posicao; }
    public void setPosicao(String posicao) { this.posicao = posicao; }
    public EstatisticaJogador getEstatisticas() { return estatisticas; }

    @Override
    public void registrarPartidas(int qtdPartidas, int minutosTotais) {
        estatisticas.adicionarPartidas(qtdPartidas, minutosTotais);
    }

    @Override
    public void registrarGols(int quantidade) {
        estatisticas.adicionarGols(quantidade);
    }

    @Override
    public void registrarAssistencias(int quantidade) {
        estatisticas.adicionarAssistencias(quantidade);
    }

    @Override
    public void registrarCartoesAmarelos(int quantidade) {
        estatisticas.adicionarCartoesAmarelos(quantidade);
    }

    @Override
    public void registrarCartoesVermelhos(int quantidade) {
        estatisticas.adicionarCartoesVermelhos(quantidade);
    }

    @Override
    public void exibirRelatorioEstatistico() {}

    @Override
    public double calcularSalarioTotal() {
        double bonus = (estatisticas.getGols() * 500.0) + (estatisticas.getAssistencias() * 300.0);
        return salarioBase + bonus;
    }

    @Override
    public String getTipoCategoria() { return "Jogador"; }

    @Override
    public String getDetalhesEspecificos() {
        return String.format("%s (#%d) | %dJ  %dG  %dA",
                posicao, numeroCamisa,
                estatisticas.getPartidas(),
                estatisticas.getGols(),
                estatisticas.getAssistencias());
    }

    @Override
    public String toCSV() {
        return String.format("JOGADOR;%d;%s;%d;%.2f;%b;%d;%s;%d;%d;%d;%d;%d;%d",
                id, nome, idade, salarioBase, contratoAtivo, numeroCamisa, posicao,
                estatisticas.getPartidas(), estatisticas.getGols(), estatisticas.getAssistencias(),
                estatisticas.getCartoesAmarelos(), estatisticas.getCartoesVermelhos(), estatisticas.getMinutosJogados())
                .replace(",", ".");
    }
}