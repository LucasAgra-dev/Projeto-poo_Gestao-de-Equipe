package times.diretoria;

public class Diretor extends CorpoDiretoria {
    private double verbaAlocada;

    public Diretor(int id, String nome, int idade, double salarioBase, String departamento, double verbaAlocada) {
        super(id, nome, idade, salarioBase, departamento);
        this.verbaAlocada = verbaAlocada;
    }

    public double getVerbaAlocada() { return verbaAlocada; }
    public void setVerbaAlocada(double verbaAlocada) { this.verbaAlocada = verbaAlocada; }

    @Override
    public double calcularSalarioTotal() {
        return salarioBase * 1.15;
    }

    @Override
    public String getTipoCategoria() { return "Diretor"; }

    @Override
    public String getDetalhesEspecificos() {
        return "Depto: " + departamento + " | Verba: R$ " + String.format("%.2f", verbaAlocada);
    }

    @Override
    public String toCSV() {
        return String.format("DIRETOR;%d;%s;%d;%.2f;%b;%s;%.2f",
                id, nome, idade, salarioBase, contratoAtivo, departamento, verbaAlocada)
                .replace(",", ".");
    }
}