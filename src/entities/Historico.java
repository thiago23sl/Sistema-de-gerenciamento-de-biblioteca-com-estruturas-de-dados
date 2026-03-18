package entities;

import java.util.*;

/**
 * Classe que gerencia o histórico de consultas de um usuário
 */
public class Historico {
    private String nomePessoa;
    private Stack<String> historicoLivros;

    /**
     * Construtor para criar um histórico para uma pessoa
     * @param nomePessoa Nome da pessoa
     */
    public Historico(String nomePessoa) {
        this.nomePessoa = nomePessoa;
        this.historicoLivros = new Stack<>();
    }

    /**
     * Retorna o nome da pessoa
     * @return Nome da pessoa
     */
    public String getNomePessoa() {
        return nomePessoa;
    }

    /**
     * Adiciona um livro ao histórico
     * @param titulo Título do livro
     */
    public void addLivro(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            historicoLivros.push(titulo);
        } else {
            System.out.println("TÍTULO INVÁLIDO.");
        }
    }

    /**
     * Exibe o histórico de livros consultados
     */
    public void mostrarHistorico() {
        if (historicoLivros.isEmpty()) {
            System.out.printf("%s AINDA NÃO PROCUROU POR NENHUM LIVRO\n", nomePessoa);
        } else {
            System.out.printf("%s PROCUROU POR ESSES LIVROS:\n", nomePessoa);
            for (String livro : historicoLivros) {
                System.out.println("- " + livro);
            }
        }
    }

    /**
     * Retorna o tamanho do histórico
     * @return Número de livros consultados
     */
    public int getTamanhoHistorico() {
        return historicoLivros.size();
    }
}
