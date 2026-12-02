package gui;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import persistencia.GerenciadorArquivo;
import times.Membro;
import times.corpotecnico.Tecnico;
import times.diretoria.Diretor;
import times.jogadores.EstatisticaJogador;
import times.jogadores.Jogador;

public class JanelaPrincipal extends JFrame {
    private List<Membro> elenco;
    private int proximoId = 1;

    // Resumo Superior
    private JLabel lblTotalMembros, lblFolhaSalarial, lblTotalGols;

    // Widgets de Formulário
    private JComboBox<String> comboTipo;
    private JTextField txtNome, txtIdade, txtSalario, txtPesquisa;
    private JTextField txtCampoExtra1, txtCampoExtra2;
    private JLabel lblExtra1, lblExtra2;
    private JCheckBox chkContratoAtivo;

    // Tabela e Filtro
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private TableRowSorter<DefaultTableModel> sorter;

    // Painel Lateral de Estatísticas e Perfil
    private JEditorPane painelDetalhesHTML;

    // Paleta de Cores
    private final Color COR_PRIMARIA = new Color(20, 61, 43);      // Verde Escuro Esportivo
    private final Color COR_DESTAQUE = new Color(34, 139, 84);     // Verde Campo
    private final Color COR_FUNDO = new Color(244, 246, 249);      // Cinza Claro Moderno
    private final Color COR_PERIGO = new Color(192, 57, 43);       // Vermelho
    private final Color COR_INFO = new Color(41, 128, 185);        // Azul

    public JanelaPrincipal() {
        super("FutManager Pro - Sistema de Gestão Esportiva");
        elenco = GerenciadorArquivo.carregarDados();
        calcularProximoId();

        configurarJanela();
        inicializarComponentes();
        atualizarTabela();
    }

    private void calcularProximoId() {
        for (Membro m : elenco) {
            if (m.getId() >= proximoId) proximoId = m.getId() + 1;
        }
    }

    private void configurarJanela() {
        setSize(1150, 700);
        setMinimumSize(new Dimension(1000, 620));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(COR_FUNDO);
        setLayout(new BorderLayout(12, 12));
    }

    private void inicializarComponentes() {
        // ==========================================
        // 1. TOPO: CABEÇALHO + DASHBOARD DE RESUMO
        // ==========================================
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(COR_PRIMARIA);
        painelTopo.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel lblTitulo = new JLabel("FUTMANAGER PRO // GESTÃO DE ELENCO");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setForeground(Color.WHITE);
        painelTopo.add(lblTitulo, BorderLayout.WEST);

        // Mini-cards de resumo no canto direito do cabeçalho
        JPanel painelKPIs = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        painelKPIs.setOpaque(false);

        lblTotalMembros = criarLabelKPI("Elenco: 0");
        lblTotalGols = criarLabelKPI("Gols do Clube: 0");
        lblFolhaSalarial = criarLabelKPI("Folha Mensal: R$ 0,00");

        painelKPIs.add(lblTotalMembros);
        painelKPIs.add(lblTotalGols);
        painelKPIs.add(lblFolhaSalarial);
        painelTopo.add(painelKPIs, BorderLayout.EAST);

        add(painelTopo, BorderLayout.NORTH);

        // ==========================================
        // 2. CENTRO: FORMULÁRIO + BUSCA + TABELA
        // ==========================================
        JPanel painelCentral = new JPanel(new BorderLayout(10, 10));
        painelCentral.setOpaque(false);
        painelCentral.setBorder(new EmptyBorder(0, 15, 0, 5));

        // Formulário
        JPanel painelForm = new JPanel(new GridLayout(4, 4, 10, 8));
        painelForm.setBackground(Color.WHITE);
        painelForm.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Dados do Profissional"),
                new EmptyBorder(8, 10, 8, 10)));

        comboTipo = new JComboBox<>(new String[]{"Jogador", "Técnico", "Diretor"});
        txtNome = new JTextField();
        txtIdade = new JTextField();
        txtSalario = new JTextField();
        txtCampoExtra1 = new JTextField();
        txtCampoExtra2 = new JTextField();
        chkContratoAtivo = new JCheckBox("Contrato Vigente / Ativo", true);
        chkContratoAtivo.setBackground(Color.WHITE);

        lblExtra1 = new JLabel("Posição:");
        lblExtra2 = new JLabel("Nº Camisa:");

        painelForm.add(new JLabel("Categoria:"));
        painelForm.add(comboTipo);
        painelForm.add(new JLabel("Nome Completo:"));
        painelForm.add(txtNome);

        painelForm.add(new JLabel("Idade:"));
        painelForm.add(txtIdade);
        painelForm.add(new JLabel("Salário Base (R$):"));
        painelForm.add(txtSalario);

        painelForm.add(lblExtra1);
        painelForm.add(txtCampoExtra1);
        painelForm.add(lblExtra2);
        painelForm.add(txtCampoExtra2);

        painelForm.add(new JLabel("Situação:"));
        painelForm.add(chkContratoAtivo);
        painelForm.add(new JLabel(""));
        painelForm.add(new JLabel(""));

        // Barra de Pesquisa
        JPanel painelBusca = new JPanel(new BorderLayout(8, 0));
        painelBusca.setOpaque(false);
        txtPesquisa = new JTextField();
        txtPesquisa.setToolTipText("Digite nome, categoria ou posição para filtrar...");
        painelBusca.add(new JLabel("Buscar no Elenco: "), BorderLayout.WEST);
        painelBusca.add(txtPesquisa, BorderLayout.CENTER);

        JPanel topoCentro = new JPanel(new BorderLayout(0, 10));
        topoCentro.setOpaque(false);
        topoCentro.add(painelForm, BorderLayout.NORTH);
        topoCentro.add(painelBusca, BorderLayout.SOUTH);

        painelCentral.add(topoCentro, BorderLayout.NORTH);

        // Tabela
        String[] colunas = {"ID", "Categoria", "Nome", "Idade", "Salário Total", "Status", "Resumo"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tabela = new JTable(modeloTabela);
        tabela.setRowHeight(26);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

        sorter = new TableRowSorter<>(modeloTabela);
        tabela.setRowSorter(sorter);

        JScrollPane scrollTabela = new JScrollPane(tabela);
        scrollTabela.getViewport().setBackground(Color.WHITE);
        painelCentral.add(scrollTabela, BorderLayout.CENTER);

        add(painelCentral, BorderLayout.CENTER);

        // ==========================================
        // 3. DIREITA: PAINEL VISUAL DE ESTATÍSTICAS
        // ==========================================
        JPanel painelDireito = new JPanel(new BorderLayout());
        painelDireito.setPreferredSize(new Dimension(330, 0));
        painelDireito.setBackground(Color.WHITE);
        painelDireito.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 5, 0, 15),
                BorderFactory.createTitledBorder("Ficha Técnica & Estatísticas")));

        painelDetalhesHTML = new JEditorPane();
        painelDetalhesHTML.setContentType("text/html");
        painelDetalhesHTML.setEditable(false);
        painelDetalhesHTML.setBackground(Color.WHITE);
        exibirFichaVazia();

        painelDireito.add(new JScrollPane(painelDetalhesHTML), BorderLayout.CENTER);
        add(painelDireito, BorderLayout.EAST);

        // ==========================================
        // 4. RODAPÉ: BOTÕES DE AÇÃO
        // ==========================================
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        painelBotoes.setBackground(new Color(232, 236, 240));

        JButton btnAdicionar = criarBotao("+ Adicionar", COR_DESTAQUE);
        JButton btnAtualizar = criarBotao("Atualizar", COR_INFO);
        JButton btnEstatisticas = criarBotao("Lançar Estatísticas / Vitórias", COR_PRIMARIA);
        JButton btnRemover = criarBotao("Remover", COR_PERIGO);
        JButton btnLimpar = criarBotao("Limpar", new Color(127, 140, 141));

        painelBotoes.add(btnAdicionar);
        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnEstatisticas);
        painelBotoes.add(btnRemover);
        painelBotoes.add(btnLimpar);

        add(painelBotoes, BorderLayout.SOUTH);

        // ==========================================
        // 5. EVENTOS
        // ==========================================
        comboTipo.addActionListener(e -> atualizarLabelsDinamicos());

        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabela.getSelectedRow() != -1) {
                preencherFormularioEFicha();
            }
        });

        txtPesquisa.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filtrarTabela(); }
            public void removeUpdate(DocumentEvent e) { filtrarTabela(); }
            public void changedUpdate(DocumentEvent e) { filtrarTabela(); }
        });

        btnAdicionar.addActionListener(e -> adicionarMembro());
        btnAtualizar.addActionListener(e -> atualizarMembro());
        btnRemover.addActionListener(e -> removerMembro());
        btnEstatisticas.addActionListener(e -> abrirModalEstatisticas());
        btnLimpar.addActionListener(e -> limparCampos());
    }

    private JLabel criarLabelKPI(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        lbl.setForeground(new Color(210, 245, 225));
        return lbl;
    }

    private JButton criarBotao(String texto, Color corFundo) {
        JButton btn = new JButton(texto);
        btn.setBackground(corFundo);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(texto.length() > 20 ? 215 : 125, 34));
        return btn;
    }

    private void filtrarTabela() {
        String texto = txtPesquisa.getText().trim();
        if (texto.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texto));
        }
    }

    private void atualizarLabelsDinamicos() {
        String selecionado = (String) comboTipo.getSelectedItem();
        if ("Jogador".equals(selecionado)) {
            lblExtra1.setText("Posição:");
            lblExtra2.setText("Nº Camisa:");
        } else if ("Técnico".equals(selecionado)) {
            lblExtra1.setText("Especialidade:");
            lblExtra2.setText("Bônus por Vitória (R$):");
        } else if ("Diretor".equals(selecionado)) {
            lblExtra1.setText("Departamento:");
            lblExtra2.setText("Verba Gestão (R$):");
        }
    }

    private void abrirModalEstatisticas() {
        int linhaView = tabela.getSelectedRow();
        if (linhaView == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um Jogador ou Técnico na tabela primeiro.");
            return;
        }

        int linhaModel = tabela.convertRowIndexToModel(linhaView);
        int id = (int) modeloTabela.getValueAt(linhaModel, 0);
        Membro m = buscarPorId(id);

        if (m instanceof Jogador) {
            Jogador j = (Jogador) m;

            JSpinner spPartidas = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
            JSpinner spMinutos = new JSpinner(new SpinnerNumberModel(0, 0, 9000, 15));
            JSpinner spGols = new JSpinner(new SpinnerNumberModel(0, 0, 50, 1));
            JSpinner spAssist = new JSpinner(new SpinnerNumberModel(0, 0, 50, 1));
            JSpinner spAmarelos = new JSpinner(new SpinnerNumberModel(0, 0, 20, 1));
            JSpinner spVermelhos = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));

            JPanel painelModal = new JPanel(new GridLayout(6, 2, 10, 8));
            painelModal.add(new JLabel("Adicionar Partidas:"));
            painelModal.add(spPartidas);
            painelModal.add(new JLabel("Adicionar Minutos em Campo:"));
            painelModal.add(spMinutos);
            painelModal.add(new JLabel("Adicionar Gols:"));
            painelModal.add(spGols);
            painelModal.add(new JLabel("Adicionar Assistências:"));
            painelModal.add(spAssist);
            painelModal.add(new JLabel("Adicionar Cartões Amarelos:"));
            painelModal.add(spAmarelos);
            painelModal.add(new JLabel("Adicionar Cartões Vermelhos:"));
            painelModal.add(spVermelhos);

            int res = JOptionPane.showConfirmDialog(this, painelModal,
                    "Lançar Desempenho: " + j.getNome(), JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (res == JOptionPane.OK_OPTION) {
                j.registrarPartidas((int) spPartidas.getValue(), (int) spMinutos.getValue());
                j.registrarGols((int) spGols.getValue());
                j.registrarAssistencias((int) spAssist.getValue());
                j.registrarCartoesAmarelos((int) spAmarelos.getValue());
                j.registrarCartoesVermelhos((int) spVermelhos.getValue());

                salvarEAtualizar();
                atualizarFichaLateral(j);
            }
        } else if (m instanceof Tecnico) {
            Tecnico t = (Tecnico) m;
            JSpinner spVitorias = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
            JPanel painelModal = new JPanel(new GridLayout(1, 2, 10, 8));
            painelModal.add(new JLabel("Quantidade de Vitórias:"));
            painelModal.add(spVitorias);

            int res = JOptionPane.showConfirmDialog(this, painelModal,
                    "Registrar Vitórias: " + t.getNome(), JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (res == JOptionPane.OK_OPTION) {
                t.registrarVitorias((int) spVitorias.getValue());
                salvarEAtualizar();
                atualizarFichaLateral(t);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Diretores não possuem lançamento de estatísticas de jogo.");
        }
    }

    private void atualizarFichaLateral(Membro m) {
        String corStatus = m.isContratoAtivo() ? "#1e8449" : "#c0392b";
        String textoStatus = m.isContratoAtivo() ? "ATIVO" : "RESCINDIDO";

        StringBuilder html = new StringBuilder();
        html.append("<html><body style='font-family: SansSerif; padding: 8px; color: #2c3e50;'>");
        html.append("<h2 style='margin: 0; color: #143d2b;'>").append(m.getNome()).append("</h2>");
        html.append("<p style='margin: 4px 0 10px 0; font-size: 11px;'><b>ID #").append(m.getId())
            .append("</b> • ").append(m.getTipoCategoria().toUpperCase())
            .append(" • <span style='color:").append(corStatus).append(";'><b>").append(textoStatus).append("</b></span></p>");
        html.append("<hr style='border: 0; border-top: 1px solid #ddd;'>");

        html.append("<p style='font-size: 12px;'><b>Idade:</b> ").append(m.getIdade()).append(" anos<br>");
        html.append("<b>Salário Base:</b> R$ ").append(String.format("%.2f", m.getSalarioBase())).append("<br>");
        html.append("<b>Remuneração Total:</b> <span style='color:#1e8449; font-size:13px;'><b>R$ ")
            .append(String.format("%.2f", m.calcularSalarioTotal())).append("</b></span></p>");

        if (m instanceof Jogador) {
            Jogador j = (Jogador) m;
            EstatisticaJogador st = j.getEstatisticas();
            double bonus = j.calcularSalarioTotal() - j.getSalarioBase();

            html.append("<div style='background-color: #f4f6f9; padding: 10px; border-radius: 6px; margin-top: 10px;'>");
            html.append("<h3 style='margin: 0 0 8px 0; color: #143d2b;'>Desempenho em Campo</h3>");
            html.append("<p style='margin: 2px 0; font-size: 12px;'><b>Posição:</b> ").append(j.getPosicao()).append(" (Camisa ").append(j.getNumeroCamisa()).append(")</p>");
            html.append("<table width='100%' style='font-size: 12px; margin-top: 6px;'>");
            html.append("<tr><td><b>Partidas:</b></td><td>").append(st.getPartidas()).append("</td></tr>");
            html.append("<tr><td><b>Minutos Jogados:</b></td><td>").append(st.getMinutosJogados()).append(" min</td></tr>");
            html.append("<tr><td><b>Gols Marcados:</b></td><td><b style='color:#1e8449;'>").append(st.getGols()).append("</b></td></tr>");
            html.append("<tr><td><b>Assistências:</b></td><td><b style='color:#2980b9;'>").append(st.getAssistencias()).append("</b></td></tr>");
            html.append("<tr><td><b>Média Gols/Jogo:</b></td><td>").append(String.format("%.2f", st.calcularMediaGolsPorJogo())).append("</td></tr>");
            html.append("<tr><td><b>Cartões Amarelos:</b></td><td style='color:#d4ac0d;'><b>").append(st.getCartoesAmarelos()).append("</b></td></tr>");
            html.append("<tr><td><b>Cartões Vermelhos:</b></td><td style='color:#c0392b;'><b>").append(st.getCartoesVermelhos()).append("</b></td></tr>");
            html.append("</table>");
            html.append("<p style='margin-top: 8px; font-size: 11px; color: #555;'>Bônus por produtividade: <b>+ R$ ")
                .append(String.format("%.2f", bonus)).append("</b></p>");
            html.append("</div>");
        } else if (m instanceof Tecnico) {
            Tecnico t = (Tecnico) m;
            html.append("<div style='background-color: #f4f6f9; padding: 10px; border-radius: 6px; margin-top: 10px;'>");
            html.append("<h3 style='margin: 0 0 8px 0; color: #143d2b;'>Comissão Técnica</h3>");
            html.append("<p style='font-size: 12px;'><b>Especialidade:</b> ").append(t.getEspecialidade()).append("<br>");
            html.append("<b>Vitórias na Temporada:</b> ").append(t.getVitoriasNoAno()).append("<br>");
            html.append("<b>Bônus por Vitória:</b> R$ ").append(String.format("%.2f", t.getBonusVitoria())).append("</p>");
            html.append("</div>");
        } else if (m instanceof Diretor) {
            Diretor d = (Diretor) m;
            html.append("<div style='background-color: #f4f6f9; padding: 10px; border-radius: 6px; margin-top: 10px;'>");
            html.append("<h3 style='margin: 0 0 8px 0; color: #143d2b;'>Gestão Executiva</h3>");
            html.append("<p style='font-size: 12px;'><b>Departamento:</b> ").append(d.getDepartamento()).append("<br>");
            html.append("<b>Orçamento sob Gestão:</b> R$ ").append(String.format("%.2f", d.getVerbaAlocada())).append("</p>");
            html.append("</div>");
        }

        html.append("</body></html>");
        painelDetalhesHTML.setText(html.toString());
    }

    private void exibirFichaVazia() {
        painelDetalhesHTML.setText(
            "<html><body style='font-family: SansSerif; padding: 20px; text-align: center; color: #7f8c8d;'>" +
            "<br><br><h3>Nenhum membro selecionado</h3>" +
            "<p style='font-size: 12px;'>Clique em um profissional na tabela ao lado para visualizar suas estatísticas detalhadas, médias e bonificações.</p>" +
            "</body></html>"
        );
    }

    private void adicionarMembro() {
        try {
            String tipo = (String) comboTipo.getSelectedItem();
            String nome = txtNome.getText().trim();
            if (nome.isEmpty()) throw new IllegalArgumentException("O nome não pode ficar vazio.");

            int idade = Integer.parseInt(txtIdade.getText().trim());
            double salario = Double.parseDouble(txtSalario.getText().trim().replace(",", "."));
            if (idade <= 0 || salario < 0) throw new IllegalArgumentException("Idade e salário devem ser valores positivos.");

            boolean ativo = chkContratoAtivo.isSelected();
            Membro novo = null;

            if ("Jogador".equals(tipo)) {
                String posicao = txtCampoExtra1.getText().trim();
                int camisa = Integer.parseInt(txtCampoExtra2.getText().trim());
                novo = new Jogador(proximoId++, nome, idade, salario, camisa, posicao);
            } else if ("Técnico".equals(tipo)) {
                String esp = txtCampoExtra1.getText().trim();
                double bonus = Double.parseDouble(txtCampoExtra2.getText().trim().replace(",", "."));
                novo = new Tecnico(proximoId++, nome, idade, salario, esp, bonus);
            } else if ("Diretor".equals(tipo)) {
                String dept = txtCampoExtra1.getText().trim();
                double verba = Double.parseDouble(txtCampoExtra2.getText().trim().replace(",", "."));
                novo = new Diretor(proximoId++, nome, idade, salario, dept, verba);
            }

            if (novo != null) {
                novo.setContratoAtivo(ativo);
                elenco.add(novo);
                salvarEAtualizar();
                limparCampos();
                JOptionPane.showMessageDialog(this, "Profissional cadastrado com sucesso!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Verifique os campos numéricos (Idade, Salário, Camisa/Bônus).", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validação", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void atualizarMembro() {
        int linhaView = tabela.getSelectedRow();
        if (linhaView == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um registro na tabela para atualizar.");
            return;
        }

        try {
            int linhaModel = tabela.convertRowIndexToModel(linhaView);
            int id = (int) modeloTabela.getValueAt(linhaModel, 0);
            Membro m = buscarPorId(id);
            if (m == null) return;

            String nome = txtNome.getText().trim();
            if (nome.isEmpty()) throw new IllegalArgumentException("O nome não pode ficar vazio.");

            m.setNome(nome);
            m.setIdade(Integer.parseInt(txtIdade.getText().trim()));
            m.setSalarioBase(Double.parseDouble(txtSalario.getText().trim().replace(",", ".")));
            m.setContratoAtivo(chkContratoAtivo.isSelected());

            if (m instanceof Jogador) {
                Jogador j = (Jogador) m;
                j.setPosicao(txtCampoExtra1.getText().trim());
                j.setNumeroCamisa(Integer.parseInt(txtCampoExtra2.getText().trim()));
            } else if (m instanceof Tecnico) {
                Tecnico t = (Tecnico) m;
                t.setEspecialidade(txtCampoExtra1.getText().trim());
                t.setBonusVitoria(Double.parseDouble(txtCampoExtra2.getText().trim().replace(",", ".")));
            } else if (m instanceof Diretor) {
                Diretor d = (Diretor) m;
                d.setDepartamento(txtCampoExtra1.getText().trim());
                d.setVerbaAlocada(Double.parseDouble(txtCampoExtra2.getText().trim().replace(",", ".")));
            }

            salvarEAtualizar();
            atualizarFichaLateral(m);
            JOptionPane.showMessageDialog(this, "Dados atualizados com sucesso!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar: Verifique os valores informados.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removerMembro() {
        int linhaView = tabela.getSelectedRow();
        if (linhaView == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um registro na tabela para remover.");
            return;
        }

        int linhaModel = tabela.convertRowIndexToModel(linhaView);
        int id = (int) modeloTabela.getValueAt(linhaModel, 0);
        Membro m = buscarPorId(id);

        if (m != null) {
            int confirm = JOptionPane.showConfirmDialog(this, "Remover " + m.getNome() + " do clube?", "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                elenco.remove(m);
                salvarEAtualizar();
                limparCampos();
            }
        }
    }

    private void preencherFormularioEFicha() {
        int linhaView = tabela.getSelectedRow();
        int linhaModel = tabela.convertRowIndexToModel(linhaView);
        int id = (int) modeloTabela.getValueAt(linhaModel, 0);
        Membro m = buscarPorId(id);
        if (m == null) return;

        comboTipo.setSelectedItem(m.getTipoCategoria());
        txtNome.setText(m.getNome());
        txtIdade.setText(String.valueOf(m.getIdade()));
        txtSalario.setText(String.valueOf(m.getSalarioBase()));
        chkContratoAtivo.setSelected(m.isContratoAtivo());

        if (m instanceof Jogador) {
            Jogador j = (Jogador) m;
            txtCampoExtra1.setText(j.getPosicao());
            txtCampoExtra2.setText(String.valueOf(j.getNumeroCamisa()));
        } else if (m instanceof Tecnico) {
            Tecnico t = (Tecnico) m;
            txtCampoExtra1.setText(t.getEspecialidade());
            txtCampoExtra2.setText(String.valueOf(t.getBonusVitoria()));
        } else if (m instanceof Diretor) {
            Diretor d = (Diretor) m;
            txtCampoExtra1.setText(d.getDepartamento());
            txtCampoExtra2.setText(String.valueOf(d.getVerbaAlocada()));
        }

        atualizarFichaLateral(m);
    }

    private void salvarEAtualizar() {
        GerenciadorArquivo.salvarDados(elenco);
        atualizarTabela();
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        double folhaTotal = 0;
        int golsTotais = 0;

        for (Membro m : elenco) {
            folhaTotal += m.calcularSalarioTotal();
            if (m instanceof Jogador) {
                golsTotais += ((Jogador) m).getEstatisticas().getGols();
            }

            Object[] linha = {
                m.getId(),
                m.getTipoCategoria(),
                m.getNome(),
                m.getIdade(),
                "R$ " + String.format("%.2f", m.calcularSalarioTotal()),
                m.isContratoAtivo() ? "Ativo" : "Rescindido",
                m.getDetalhesEspecificos()
            };
            modeloTabela.addRow(linha);
        }

        lblTotalMembros.setText("Elenco: " + elenco.size());
        lblTotalGols.setText("Gols do Clube: " + golsTotais);
        lblFolhaSalarial.setText(String.format("Folha Mensal: R$ %.2f", folhaTotal));
    }

    private void limparCampos() {
        tabela.clearSelection();
        txtNome.setText("");
        txtIdade.setText("");
        txtSalario.setText("");
        txtCampoExtra1.setText("");
        txtCampoExtra2.setText("");
        chkContratoAtivo.setSelected(true);
        exibirFichaVazia();
    }

    private Membro buscarPorId(int id) {
        for (Membro m : elenco) {
            if (m.getId() == id) return m;
        }
        return null;
    }
}