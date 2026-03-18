package entities;

import java.util.*;

/**
 * Classe que gerencia a biblioteca e todas as operacoes de livros
 * Implementa funcionalidades de adicionar, remover, buscar livros,
 * gerenciar filas de espera, historicos e recomendacoes
 */
public class Biblioteca {
    private List<Livro> livros;
    private Map<String, Queue<String>> filaEspera;
    private Map<String, Stack<Livro>> historico;
    private Grafo grafo;

    public Biblioteca() {
        this.livros = new ArrayList<>();
        this.filaEspera = new HashMap<>();
        this.historico = new HashMap<>();
        this.grafo = new Grafo();
    }

    /**
     * Adiciona um novo livro a biblioteca
     * @param nome Nome do livro
     * @param autor Autor do livro
     * @param anoPublicacao Ano de publicacao do livro
     */
    public void adicionarLivros(String nome, String autor, int anoPublicacao) {
        if (nome == null || nome.trim().isEmpty() || autor == null || autor.trim().isEmpty()) {
            System.out.println("DADOS INV\u00c1LIDOS. T\u00cdTULO E AUTOR S\u00c3O OBRIGAT\u00d3RIOS.");
            return;
        }
        if (anoPublicacao < 0 || anoPublicacao > Calendar.getInstance().get(Calendar.YEAR)) {
            System.out.println("ANO DE PUBLICA\u00c7\u00c3O INV\u00c1LIDO.");
            return;
        }
        Livro livro = new Livro(nome, autor, anoPublicacao);
        livros.add(livro);
        grafo.adicionarLivro(livro);
        System.out.println("LIVRO ADICIONADO COM SUCESSO!");
    }

    /**
     * Remove um livro da biblioteca
     * @param nome Nome do livro a ser removido
     */
    public void removerLivro(String nome) {
        Livro livro = procurarLivros(nome);
        if (livro != null) {
            livros.remove(livro);
            grafo.removerLivro(livro);
            filaEspera.remove(nome);
            System.out.println("LIVRO REMOVIDO COM SUCESSO!");
        } else {
            System.out.println("LIVRO NÃO ENCONTRADO.");
        }
    }

    /**
     * Procura um livro pelo titulo (case-insensitive)
     * @param nome Nome do livro a procurar
     * @return O livro encontrado ou null
     */
    public Livro procurarLivros(String nome) {
        for (Livro l : livros) {
            if (l.getNomeLivro().equalsIgnoreCase(nome)) {
                return l;
            }
        }
        return null;
    }

    /**
     * Lista todos os livros cadastrados na biblioteca
     */
    public void listarLivros() {
        if (livros.isEmpty()) {
            System.out.println("NENHUM LIVRO CADASTRADO.");
            return;
        }
        for (Livro l : livros) {
            System.out.println(l);
        }
    }

    public void adicionarListaEspera(String titulo, String usuario) {
        if (titulo == null || titulo.trim().isEmpty() || usuario == null || usuario.trim().isEmpty()) {
            System.out.println("TíTULO DO LIVRO E NOME DO USUÁRIO SÃO OBRIGATÓRIOS.");
            return;
        }
        if (procurarLivros(titulo) == null) {
            System.out.println("LIVRO NÃO ENCONTRADO.");
            return;
        }
        filaEspera.putIfAbsent(titulo, new LinkedList<>());
        filaEspera.get(titulo).add(usuario);
        System.out.println(usuario + " ADICIONADO À FILA DE ESPERA.");
    }

    /**
     * Libera um livro para o próximo usuário na fila de espera
     * @param titulo Título do livro a liberar
     */
    public void liberarLivro(String titulo) {
        Queue<String> fila = filaEspera.get(titulo);
        if (fila == null || fila.isEmpty()) {
            System.out.println("NÃO HÁ USUÁRIOS NA FILA PARA ESTE LIVRO.");
        } else {
            String proximoUsuario = fila.poll();
            System.out.println("LIVRO LIBERADO PARA: " + proximoUsuario);
        }
    }

    /**
     * Registra uma consulta de livro para um usuário
     * @param usuario Nome do usuário
     * @param tituloLivro Título do livro consultado
     */
    public void registrarConsulta(String usuario, String tituloLivro) {
        Livro livro = procurarLivros(tituloLivro);
        if (livro == null) {
            System.out.println("LIVRO NÃO ENCONTRADO.");
            return;
        }

        historico.putIfAbsent(usuario, new Stack<>());
        historico.get(usuario).push(livro);
        System.out.println("CONSULTA REGISTRADA.");
    }

    /**
     * Exibe o histórico de consultas de um usuário
     * @param usuario Nome do usuário
     */
    public void exibirHistorico(String usuario) {
        Stack<Livro> historicoUsuario = historico.get(usuario);
        if (historicoUsuario == null || historicoUsuario.isEmpty()) {
            System.out.println("NENHUMA CONSULTA REGISTRADA.");
            return;
        }

        System.out.println("HISTÓRICO DE CONSULTA DE " + usuario + ":");
        for (Livro l : historicoUsuario) {
            System.out.println("- " + l.getNomeLivro());
        }
    }

    /**
     * Adiciona uma recomendação entre dois livros com peso
     * @param tituloOrigem Título do livro base
     * @param tituloDestino Título do livro recomendado
     * @param peso Peso da recomendação
     * @return true se recomendação foi adicionada, false caso contrário
     */
    public boolean recomendarLivroComPeso(String tituloOrigem, String tituloDestino, int peso) {
        Livro origem = procurarLivros(tituloOrigem);
        Livro destino = procurarLivros(tituloDestino);

        if (origem == null || destino == null) {
            return false;
        }

        grafo.adicionarRecomendacaoComPeso(origem, destino, peso);
        return true;
    }

    /**
     * Exibe todas as recomendações de livros cadastradas
     */
    public void exibirRecomendacoes() {
        grafo.exibirRecomendacoes();
    }

    public Grafo getGrafo() {
        return grafo;
    }

    public List<Livro> getLivros() {
        return livros;
    }
}

