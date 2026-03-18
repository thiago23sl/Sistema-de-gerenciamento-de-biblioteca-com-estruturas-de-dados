package entities;

/**
 * Classe que representa um livro na biblioteca
 */
public class Livro {
    private String nomeLivro;
    private String autor;
    private int anoPublicacao;

    /**
     * Construtor para criar um novo livro
     * @param nomeLivro Nome do livro
     * @param autor Autor do livro
     * @param anoPublicacao Ano de publicação do livro
     */
    public Livro(String nomeLivro, String autor, int anoPublicacao) {
        this.nomeLivro = nomeLivro;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
    }

    public String getNomeLivro() {
        return nomeLivro;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    @Override
    public String toString() {
        return String.format("\nLIVRO: %s\nAUTOR: %s\nANO DA PUBLICAÇÃO: %d", nomeLivro, autor, anoPublicacao);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Livro livro = (Livro) obj;
        return nomeLivro.equalsIgnoreCase(livro.nomeLivro);
    }

    @Override
    public int hashCode() {
        return nomeLivro.toLowerCase().hashCode();
    }
}