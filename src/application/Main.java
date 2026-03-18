// Thiago Silva Lima

package application;

import entities.*;
import java.util.*;

/**
 * Classe principal que executa o sistema de gerenciamento da biblioteca.
 * 
 * Sistema completo que oferece funcionalidades de:
 * - Adicionar, remover e buscar livros
 * - Gerenciar filas de espera
 * - Registrar e visualizar históricos de consultas
 * - Adicionar recomendações entre livros com pesos
 * - Encontrar caminhos mais próximos usando algoritmo de Dijkstra
 * 
 * @author Thiago Silva Lima
 * @version 2.1
 */
public class Main {
    private static final Biblioteca biblioteca = new Biblioteca();
    private static final Scanner scanner = new Scanner(System.in);
    private static final String SEPARADOR_MENU = "=".repeat(50);
    private static final String TITULO_MENU = "SISTEMA DE GERENCIAMENTO DE BIBLIOTECA";

    /**
     * Método principal que inicia a aplicação
     * 
     * @param args Argumentos da linha de comando (não utilizados)
     */
    public static void main(String[] args) {
        try {
            exibirBoasVindas();
            carregarDadosIniciais();
            executarMenu();
        } catch (Exception e) {
            System.err.println("\n[ERRO FATAL] " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
            System.out.println("\nAplicação finalizada. Até logo!");
        }
    }

    /**
     * Exibe a tela de boas-vindas do sistema
     */
    private static void exibirBoasVindas() {
        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println(TITULO_MENU.toUpperCase());
        System.out.println("Versão 2.1 - Sistema Profissional");
        System.out.println(SEPARADOR_MENU);
    }

    /**
     * Carrega dados iniciais na biblioteca (livros e recomendações)
     */
    private static void carregarDadosIniciais() {
        System.out.println("\n[CARREGANDO] Inicializando biblioteca com dados padrão...\n");
        adicionarLivrosIniciais();
        adicionarRecomendacoesIniciais();
        System.out.println("[SUCESSO] Sistema inicializado com sucesso!\n");
    }

    /**
     * Adiciona livros iniciais à biblioteca com validação
     */
    private static void adicionarLivrosIniciais() {
        String[][] livros = {
            {"Harry Potter e a Pedra Filosofal", "J.K. Rowling", "1997"},
            {"O Senhor dos Anéis: A Sociedade do Anel", "J.R.R. Tolkien", "1954"},
            {"Jogos Vorazes", "Suzanne Collins", "2008"},
            {"Duna", "Frank Herbert", "1965"},
            {"Percy Jackson e o Ladrão de Raios", "Rick Riordan", "2005"},
            {"A Seleção", "Kiera Cass", "2012"},
            {"O Código Da Vinci", "Dan Brown", "2003"},
            {"It: A Coisa", "Stephen King", "1986"},
            {"Corte de Espinhos e Rosas", "Sarah J. Maas", "2015"},
            {"Os Sete Maridos de Evelyn Hugo", "Taylor Jenkins Reid", "2017"}
        };

        for (String[] livro : livros) {
            try {
                int ano = Integer.parseInt(livro[2]);
                biblioteca.adicionarLivros(livro[0], livro[1], ano);
            } catch (NumberFormatException e) {
                System.err.println("[AVISO] Erro ao carregar livro: " + livro[0]);
            }
        }
    }

    /**
     * Adiciona recomendações iniciais entre livros com pesos variados
     */
    private static void adicionarRecomendacoesIniciais() {
        // Recomendações com peso 1
        String[][] rec1 = {
            {"Harry Potter e a Pedra Filosofal", "Percy Jackson e o Ladrão de Raios"},
            {"Jogos Vorazes", "A Seleção"},
            {"Corte de Espinhos e Rosas", "Os Sete Maridos de Evelyn Hugo"},
            {"O Senhor dos Anéis: A Sociedade do Anel", "Duna"},
            {"O Código Da Vinci", "It: A Coisa"}
        };

        for (String[] rec : rec1) {
            biblioteca.recomendarLivroComPeso(rec[0], rec[1], 1);
        }

        // Recomendações com peso 2
        String[][] rec2 = {
            {"A Seleção", "Corte de Espinhos e Rosas"},
            {"Os Sete Maridos de Evelyn Hugo", "A Seleção"},
            {"Jogos Vorazes", "Corte de Espinhos e Rosas"},
            {"Duna", "It: A Coisa"},
            {"O Código Da Vinci", "Duna"}
        };

        for (String[] rec : rec2) {
            biblioteca.recomendarLivroComPeso(rec[0], rec[1], 2);
        }

        // Recomendações com peso 3
        String[][] rec3 = {
            {"Harry Potter e a Pedra Filosofal", "Jogos Vorazes"},
            {"Percy Jackson e o Ladrão de Raios", "A Seleção"},
            {"O Senhor dos Anéis: A Sociedade do Anel", "It: A Coisa"},
            {"Os Sete Maridos de Evelyn Hugo", "O Código Da Vinci"},
            {"Duna", "Corte de Espinhos e Rosas"}
        };

        for (String[] rec : rec3) {
            biblioteca.recomendarLivroComPeso(rec[0], rec[1], 3);
        }

        // Recomendações com peso 4
        String[][] rec4 = {
            {"It: A Coisa", "Os Sete Maridos de Evelyn Hugo"},
            {"Corte de Espinhos e Rosas", "Harry Potter e a Pedra Filosofal"},
            {"A Seleção", "O Senhor dos Anéis: A Sociedade do Anel"},
            {"Percy Jackson e o Ladrão de Raios", "O Código Da Vinci"},
            {"Jogos Vorazes", "Duna"}
        };

        for (String[] rec : rec4) {
            biblioteca.recomendarLivroComPeso(rec[0], rec[1], 4);
        }
    }

    /**
     * Executa o menu principal da aplicação em loop
     */
    private static void executarMenu() {
        boolean rodando = true;

        while (rodando) {
            exibirMenuPrincipal();
            int opcao = obterOpcaoMenu();

            try {
                rodando = processarOpcao(opcao);
            } catch (Exception e) {
                System.err.println("[ERRO] Operação falhou: " + e.getMessage());
            }
        }
    }

    /**
     * Exibe o menu principal de opcoes
     */
    private static void exibirMenuPrincipal() {
        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println("MENU PRINCIPAL");
        System.out.println(SEPARADOR_MENU);
        System.out.println("[1]  Adicionar Livro");
        System.out.println("[2]  Remover Livro");
        System.out.println("[3]  Listar Livros");
        System.out.println("[4]  Buscar Livro");
        System.out.println("[5]  Adicionar à Fila de Espera");
        System.out.println("[6]  Liberar Livro para Próximo da Fila");
        System.out.println("[7]  Registrar Consulta de Livro");
        System.out.println("[8]  Ver Histórico de Consultas");
        System.out.println("[9]  Adicionar Recomendação Entre Livros");
        System.out.println("[10] Visualizar Todas as Recomendações");
        System.out.println("[11] Encontrar Caminhos Mais Próximos (Dijkstra)");
        System.out.println("[0]  Sair da Aplicação");
        System.out.println(SEPARADOR_MENU);
        System.out.print("Escolha uma opção: ");
    }

    /**
     * Obtém e valida a opção do menu do usuário
     * 
     * @return Opção selecionada pelo usuário
     */
    private static int obterOpcaoMenu() {
        try {
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("[AVISO] Por favor, digite uma opção válida.");
                return -1;
            }
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("[ERRO] Digite um número inteiro válido.");
            return -1;
        }
    }

    /**
     * Processa a opção selecionada no menu
     * 
     * @param opcao Opção selecionada pelo usuário
     * @return true se a aplicação deve continuar rodando, false caso contrário
     */
    private static boolean processarOpcao(int opcao) {
        return switch (opcao) {
            case 1 -> adicionarLivro();
            case 2 -> removerLivro();
            case 3 -> listarLivros();
            case 4 -> buscarLivro();
            case 5 -> adicionarFilaEspera();
            case 6 -> liberarLivro();
            case 7 -> registrarConsulta();
            case 8 -> exibirHistorico();
            case 9 -> adicionarRecomendacao();
            case 10 -> visualizarRecomendacoes();
            case 11 -> encontrarCaminhos();
            case 0 -> {
                System.out.println("\n[AVISO] Encerrando aplicação...");
                yield false;
            }
            default -> {
                System.out.println("[ERRO] Opção inválida! Digite um número entre 0 e 11.");
                yield true;
            }
        };
    }

    /**
     * Opção 1: Adiciona um novo livro à biblioteca com validação
     */
    private static boolean adicionarLivro() {
        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println("ADICIONAR NOVO LIVRO");
        System.out.println(SEPARADOR_MENU);

        System.out.print("Título do livro: ");
        String titulo = lerEntrada();
        if (titulo == null) return true;

        System.out.print("Autor do livro: ");
        String autor = lerEntrada();
        if (autor == null) return true;

        System.out.print("Ano de publicação: ");
        Integer ano = lerInteger();
        if (ano == null) return true;

        int anoAtual = Calendar.getInstance().get(Calendar.YEAR);
        if (ano < 0 || ano > anoAtual) {
            System.out.println("[ERRO] Ano inválido. Deve estar entre 0 e " + anoAtual + ".");
            pausa();
            return true;
        }

        biblioteca.adicionarLivros(titulo, autor, ano);
        pausa();
        return true;
    }

    /**
     * Opção 2: Remove um livro da biblioteca
     */
    private static boolean removerLivro() {
        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println("REMOVER LIVRO");
        System.out.println(SEPARADOR_MENU);

        System.out.print("Título do livro a remover: ");
        String titulo = lerEntrada();
        if (titulo == null) return true;

        biblioteca.removerLivro(titulo);
        pausa();
        return true;
    }

    /**
     * Opção 3: Lista todos os livros cadastrados
     */
    private static boolean listarLivros() {
        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println("LISTA DE LIVROS");
        System.out.println(SEPARADOR_MENU);
        biblioteca.listarLivros();
        pausa();
        return true;
    }

    /**
     * Opção 4: Busca um livro específico pelo título
     */
    private static boolean buscarLivro() {
        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println("BUSCAR LIVRO");
        System.out.println(SEPARADOR_MENU);

        System.out.print("Título do livro a buscar: ");
        String titulo = lerEntrada();
        if (titulo == null) return true;

        Livro livro = biblioteca.procurarLivros(titulo);
        if (livro != null) {
            System.out.println("\n[ENCONTRADO]");
            System.out.println(livro);
        } else {
            System.out.println("\n[RESULTADO] Livro não encontrado na biblioteca.");
        }
        pausa();
        return true;
    }

    /**
     * Opção 5: Adiciona um usuário à fila de espera de um livro
     */
    private static boolean adicionarFilaEspera() {
        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println("ADICIONAR À FILA DE ESPERA");
        System.out.println(SEPARADOR_MENU);

        System.out.print("Título do livro: ");
        String titulo = lerEntrada();
        if (titulo == null) return true;

        System.out.print("Seu nome: ");
        String nome = lerEntrada();
        if (nome == null) return true;

        biblioteca.adicionarListaEspera(titulo, nome);
        pausa();
        return true;
    }

    /**
     * Opção 6: Libera um livro para o próximo usuário da fila
     */
    private static boolean liberarLivro() {
        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println("LIBERAR LIVRO");
        System.out.println(SEPARADOR_MENU);

        System.out.print("Título do livro a liberar: ");
        String titulo = lerEntrada();
        if (titulo == null) return true;

        biblioteca.liberarLivro(titulo);
        pausa();
        return true;
    }

    /**
     * Opção 7: Registra uma consulta de livro para um usuário
     */
    private static boolean registrarConsulta() {
        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println("REGISTRAR CONSULTA");
        System.out.println(SEPARADOR_MENU);

        System.out.print("Seu nome: ");
        String nome = lerEntrada();
        if (nome == null) return true;

        System.out.print("Título do livro: ");
        String titulo = lerEntrada();
        if (titulo == null) return true;

        biblioteca.registrarConsulta(nome, titulo);
        pausa();
        return true;
    }

    /**
     * Opção 8: Exibe o histórico de consultas de um usuário
     */
    private static boolean exibirHistorico() {
        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println("HISTÓRICO DE CONSULTAS");
        System.out.println(SEPARADOR_MENU);

        System.out.print("Seu nome: ");
        String nome = lerEntrada();
        if (nome == null) return true;

        biblioteca.exibirHistorico(nome);
        pausa();
        return true;
    }

    /**
     * Opção 9: Adiciona uma recomendação entre dois livros com peso validado
     */
    private static boolean adicionarRecomendacao() {
        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println("ADICIONAR RECOMENDAÇÃO");
        System.out.println(SEPARADOR_MENU);

        System.out.print("Título do livro base: ");
        String tituloBase = lerEntrada();
        if (tituloBase == null) return true;

        Livro livroBase = biblioteca.procurarLivros(tituloBase);
        if (livroBase == null) {
            System.out.println("[ERRO] Livro base não encontrado na biblioteca.");
            pausa();
            return true;
        }

        System.out.print("Título do livro recomendado: ");
        String tituloRecomendado = lerEntrada();
        if (tituloRecomendado == null) return true;

        Livro livroRecomendado = biblioteca.procurarLivros(tituloRecomendado);
        if (livroRecomendado == null) {
            System.out.println("[ERRO] Livro recomendado não encontrado na biblioteca.");
            pausa();
            return true;
        }

        if (tituloBase.equalsIgnoreCase(tituloRecomendado)) {
            System.out.println("[AVISO] Um livro não pode ser recomendação de si mesmo.");
            pausa();
            return true;
        }

        System.out.print("Peso da recomendação (valor positivo): ");
        Integer peso = lerInteger();
        if (peso == null || peso <= 0) {
            System.out.println("[ERRO] Peso deve ser um número positivo.");
            pausa();
            return true;
        }

        boolean sucesso = biblioteca.recomendarLivroComPeso(tituloBase, tituloRecomendado, peso);

        if (sucesso) {
            System.out.println("\n[SUCESSO] Recomendação adicionada com sucesso!");
            System.out.println("  De: " + tituloBase);
            System.out.println("  Para: " + tituloRecomendado);
            System.out.println("  Peso: " + peso);
        } else {
            System.out.println("\n[ERRO] Não foi possível adicionar a recomendação.");
        }
        pausa();
        return true;
    }

    /**
     * Opção 10: Visualiza todas as recomendações cadastradas
     */
    private static boolean visualizarRecomendacoes() {
        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println("VISUALIZAR RECOMENDAÇÕES");
        System.out.println(SEPARADOR_MENU);
        biblioteca.exibirRecomendacoes();
        pausa();
        return true;
    }

    /**
     * Opção 11: Encontra caminhos mais próximos usando algoritmo de Dijkstra
     */
    private static boolean encontrarCaminhos() {
        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println("ALGORITMO DE DIJKSTRA - CAMINHOS MAIS PRÓXIMOS");
        System.out.println(SEPARADOR_MENU);

        System.out.print("Título do livro de origem: ");
        String tituloOrigem = lerEntrada();
        if (tituloOrigem == null) return true;

        Livro origem = biblioteca.procurarLivros(tituloOrigem);
        if (origem == null) {
            System.out.println("[ERRO] Livro de origem não encontrado.");
            pausa();
            return true;
        }

        Map<Livro, Integer> caminhos = biblioteca.getGrafo().dijkstra(origem);

        System.out.println("\n" + SEPARADOR_MENU);
        System.out.println("CAMINHOS A PARTIR DE: " + origem.getNomeLivro().toUpperCase());
        System.out.println(SEPARADOR_MENU);

        boolean encontrouCaminho = false;
        for (Map.Entry<Livro, Integer> entry : caminhos.entrySet()) {
            if (!entry.getKey().equals(origem) && entry.getValue() != Integer.MAX_VALUE) {
                System.out.printf("→ %s (distância: %d)%n", entry.getKey().getNomeLivro(), entry.getValue());
                encontrouCaminho = true;
            }
        }

        if (!encontrouCaminho) {
            System.out.println("[RESULTADO] Nenhum caminho disponível a partir deste livro.");
        }

        pausa();
        return true;
    }

    /**
     * Lê uma entrada de texto do usuário com validação
     * 
     * @return String validada ou null se o usuário cancelar
     */
    private static String lerEntrada() {
        try {
            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                System.out.println("[ERRO] Campo obrigatório. Digite algo válido.");
                return null;
            }
            return entrada;
        } catch (Exception e) {
            System.out.println("[ERRO] Falha ao ler entrada: " + e.getMessage());
            return null;
        }
    }

    /**
     * Lê um número inteiro do usuário com validação de formato
     * 
     * @return Integer validado ou null se inválido
     */
    private static Integer lerInteger() {
        try {
            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                System.out.println("[ERRO] Campo obrigatório.");
                return null;
            }
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            System.out.println("[ERRO] Digite um número inteiro válido.");
            return null;
        }
    }

    /**
     * Pausa a execução aguardando entrada do usuário
     */
    private static void pausa() {
        System.out.print("\n→ Pressione ENTER para continuar...");
        try {
            scanner.nextLine();
        } catch (Exception ignored) {
        }
    }
}
