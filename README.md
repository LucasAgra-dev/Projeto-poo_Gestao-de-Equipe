# FutManager Pro - Sistema de Gerenciamento de Clube de Futebol

## Descrição das Funcionalidades
O **FutManager Pro** é uma aplicação desktop desenvolvida em Java com **Interface Gráfica (Java Swing)** e **Persistência de Dados em CSV** para gerenciar o elenco, corpo técnico e diretoria de um clube de futebol profissional.

O projeto aplica os pilares da Programação Orientada a Objetos (Abstração, Herança, Encapsulamento, Polimorfismo, Interfaces e Composição) e oferece as seguintes funcionalidades:

- **Interface Gráfica Completa (GUI):** Janela organizada contendo caixas de texto (`JTextField`), menu suspenso dinâmico (`JComboBox`), caixa de seleção de status contratual (`JCheckBox`), tabela interativa (`JTable`) e ficha lateral de desempenho.
- **CRUD Completo com Validação:** Inserção, listagem, atualização e exclusão de registros com tratamento de exceções numéricas e validação de campos obrigatórios.
- **Persistência Automática em Arquivo:** Todas as alterações (cadastros, edições, remoções e estatísticas) são salvas automaticamente no arquivo `clube_dados.csv` e recarregadas ao abrir o sistema.
- **Estatísticas e Bonificações:** Lançamento em lote de partidas, minutos jogados, gols, assistências, cartões e vitórias, refletindo automaticamente no cálculo salarial e nas médias exibidas na ficha técnica.

## Como Executar o Projeto

### Pré-requisitos
- Java Development Kit (JDK) 8 ou superior instalado.

### Passo a Passo pelo Terminal
1. Abra o terminal na pasta `Trabalho_poo`:
   ```bash
   cd Trabalho_poo
