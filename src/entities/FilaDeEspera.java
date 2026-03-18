package entities;

import java.util.*;

/**
 * Classe que gerencia a fila de espera para um livro específico
 */
public class FilaDeEspera {
    private String titulo;
    private Queue<String> filaDeEspera;

    /**
     * Construtor para criar uma fila de espera para um livro
     * @param titulo Título do livro
     */
    public FilaDeEspera(String titulo) {
        this.titulo = titulo;
        this.filaDeEspera = new LinkedList<>();
    }

    /**
     * Retorna o título do livro
     * @return Título do livro
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Adiciona uma pessoa a fila de espera
     * @param pessoa Nome da pessoa a adicionar
     */
    public void adicionarPessoa(String pessoa) {
        if (pessoa != null && !pessoa.trim().isEmpty()) {
            filaDeEspera.add(pessoa);
            System.out.printf("%s FOI ADICIONADO A LISTA DE ESPERA\n", pessoa);
        } else {
            System.out.println("NOME INVÁLIDO.");
        }
    }

    /**
     * Retorna e remove a próxima pessoa da fila
     * @return Nome da próxima pessoa ou null se a fila estiver vazia
     */
    public String proximaPessoa() {
        return filaDeEspera.poll();
    }

    /**
     * Verifica se há pessoas na fila de espera
     * @return true se há pessoas, false caso contrário
     */
    public boolean pessoaEmEspera() {
        return !filaDeEspera.isEmpty();
    }

    /**
     * Retorna o tamanho da fila
     * @return Número de pessoas na fila
     */
    public int getTamanhoFila() {
        return filaDeEspera.size();
    }
}