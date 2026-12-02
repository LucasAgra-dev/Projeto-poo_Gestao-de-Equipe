# FutManager GUI - Sistema de Gerenciamento de Clube de Futebol

## Descrição das Funcionalidades
O **FutManager GUI** é uma aplicação desktop em Java desenvolvida com **Java Swing** e **Persistência em CSV** para gerenciar o elenco, corpo técnico e diretoria de um clube de futebol[cite: 14, 15].

- **Interface Gráfica Completa (GUI):** Janela organizada contendo caixas de texto (`JTextField`), menu suspenso dinâmico (`JComboBox`), caixa de seleção de contrato (`JCheckBox`) e tabela interativa (`JTable`)[cite: 15].
- **CRUD Completo com Validação:** Inserção, listagem, atualização e exclusão de registros com tratamento de exceções numéricas e campos obrigatórios[cite: 14, 15].
- **Persistência Automática em Arquivo:** Todas as alterações (cadastros, edições, remoções e estatísticas) são salvas automaticamente no arquivo `clube_dados.csv` e recarregadas na abertura do sistema[cite: 15].
- **Estatísticas e Bonificações:** Registro de gols, assistências, cartões, partidas e vitórias que refletem diretamente no cálculo polimórfico do salário total.

## Como Executar o Projeto

### Pré-requisitos
- Java Development Kit (JDK) 8 ou superior instalado.

### Passo a Passo
1. Abra o terminal na pasta `src` do projeto:
   ```bash
   cd src