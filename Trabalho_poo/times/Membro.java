package times;

import times.interfaces.IContratavel;

public abstract class Membro implements IContratavel {
    protected int id;
    protected String nome;
    protected int idade;
    protected double salarioBase;
    protected boolean contratoAtivo;

    public Membro(int id, String nome, int idade, double salarioBase) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.salarioBase = salarioBase;
        this.contratoAtivo = true;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }
    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }
    public boolean isContratoAtivo() { return contratoAtivo; }
    public void setContratoAtivo(boolean contratoAtivo) { this.contratoAtivo = contratoAtivo; }

    public abstract double calcularSalarioTotal();
    public abstract String getTipoCategoria();
    public abstract String getDetalhesEspecificos();
    public abstract String toCSV();

    @Override
    public void renovarContrato(int mesesAdicionais) {
        this.contratoAtivo = true;
    }

    @Override
    public void rescindirContrato() {
        this.contratoAtivo = false;
    }
}