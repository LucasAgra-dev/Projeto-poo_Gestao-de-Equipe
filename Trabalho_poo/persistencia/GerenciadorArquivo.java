package persistencia;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import times.Membro;
import times.corpotecnico.Tecnico;
import times.diretoria.Diretor;
import times.jogadores.Jogador;

public class GerenciadorArquivo {
    private static final String CAMINHO_ARQUIVO = "clube_dados.csv";

    public static void salvarDados(List<Membro> elenco) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CAMINHO_ARQUIVO))) {
            for (Membro m : elenco) {
                writer.write(m.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar dados: " + e.getMessage());
        }
    }

    public static List<Membro> carregarDados() {
        List<Membro> lista = new ArrayList<>();
        File arquivo = new File(CAMINHO_ARQUIVO);
        if (!arquivo.exists()) {
            return lista;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;
                String[] p = linha.split(";");
                
                String tipo = p[0];
                int id = Integer.parseInt(p[1]);
                String nome = p[2];
                int idade = Integer.parseInt(p[3]);
                double salarioBase = Double.parseDouble(p[4]);
                boolean ativo = Boolean.parseBoolean(p[5]);

                Membro m = null;
                if (tipo.equals("JOGADOR")) {
                    int camisa = Integer.parseInt(p[6]);
                    String posicao = p[7];
                    Jogador j = new Jogador(id, nome, idade, salarioBase, camisa, posicao);
                    
                    int partidas = Integer.parseInt(p[8]);
                    int gols = Integer.parseInt(p[9]);
                    int assistencias = Integer.parseInt(p[10]);
                    int amarelos = Integer.parseInt(p[11]);
                    int vermelhos = Integer.parseInt(p[12]);
                    int minutos = Integer.parseInt(p[13]);
                    j.getEstatisticas().carregarDados(partidas, gols, assistencias, amarelos, vermelhos, minutos);
                    m = j;
                } else if (tipo.equals("TECNICO")) {
                    String esp = p[6];
                    double bonus = Double.parseDouble(p[7]);
                    int vitorias = Integer.parseInt(p[8]);
                    Tecnico t = new Tecnico(id, nome, idade, salarioBase, esp, bonus);
                    t.setVitoriasNoAno(vitorias);
                    m = t;
                } else if (tipo.equals("DIRETOR")) {
                    String dept = p[6];
                    double verba = Double.parseDouble(p[7]);
                    m = new Diretor(id, nome, idade, salarioBase, dept, verba);
                }

                if (m != null) {
                    m.setContratoAtivo(ativo);
                    lista.add(m);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Erro ao carregar dados: " + e.getMessage());
        }
        return lista;
    }
}