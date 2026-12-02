package times.corpotecnico;

public class Tecnico extends CorpoTecnico {
    private double bonusVitoria;
    private int vitoriasNoAno;

    public Tecnico(int id, String nome, int idade, double salarioBase, String especialidade, double bonusVitoria) {
        super(id, nome, idade, salarioBase, especialidade);
        this.bonusVitoria = bonusVitoria;
        this.vitoriasNoAno = 0;
    }

    public double getBonusVitoria() { return bonusVitoria; }
    public void setBonusVitoria(double bonusVitoria) { this.bonusVitoria = bonusVitoria; }
    public int getVitoriasNoAno() { return vitoriasNoAno; }
    public void setVitoriasNoAno(int vitoriasNoAno) { this.vitoriasNoAno = vitoriasNoAno; }

    public void registrarVitorias(int quantidade) {
        if (quantidade > 0) this.vitoriasNoAno += quantidade;
    }

    @Override
    public double calcularSalarioTotal() {
        return salarioBase + (vitoriasNoAno * bonusVitoria);
    }

    @Override
    public String getTipoCategoria() { return "Técnico"; }

    @Override
    public String getDetalhesEspecificos() {
        return String.format("%s | Vitórias: %d", especialidade, vitoriasNoAno);
    }

    @Override
    public String toCSV() {
        return String.format("TECNICO;%d;%s;%d;%.2f;%b;%s;%.2f;%d",
                id, nome, idade, salarioBase, contratoAtivo, especialidade, bonusVitoria, vitoriasNoAno)
                .replace(",", ".");
    }
}