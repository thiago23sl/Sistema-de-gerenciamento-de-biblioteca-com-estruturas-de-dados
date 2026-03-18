package entities;

import java.util.*;

/**
 * Classe que implementa um grafo para recomendacoes de livros
 * Utiliza algoritmo de Dijkstra para encontrar caminhos mais proximos entre livros
 */
public class Grafo {
    private Map<Livro, Map<Livro, Integer>> grafo;

    public Grafo() {
        this.grafo = new HashMap<>();
    }

    /**
     * Adiciona um novo livro ao grafo
     * @param livro O livro a ser adicionado
     */
    public void adicionarLivro(Livro livro) {
        grafo.putIfAbsent(livro, new HashMap<>());
    }

    /**
     * Adiciona uma recomendacao entre dois livros com um peso
     * @param origem Livro de origem
     * @param destino Livro recomendado
     * @param peso Peso da recomendacao
     */
    public void adicionarRecomendacaoComPeso(Livro origem, Livro destino, int peso) {
        grafo.putIfAbsent(origem, new HashMap<>());
        grafo.putIfAbsent(destino, new HashMap<>());
        grafo.get(origem).put(destino, peso);
    }

    /**
     * Exibe todas as recomendacoes de livros
     */
    public void exibirRecomendacoes() {
        if (grafo.isEmpty()) {
            System.out.println("NÃO HÁ LIVROS CADASTRADOS, PORTANTO NÃO HÁ NADA PARA EXIBIR.");
            return;
        }

        for (Livro livro : grafo.keySet()) {
            System.out.println("SE VOCÊ GOSTOU DE \"" + livro.getNomeLivro() + "\", TALVEZ GOSTE DE:");

            Map<Livro, Integer> recomendados = grafo.get(livro);

            if (recomendados != null && !recomendados.isEmpty()) {
                for (Map.Entry<Livro, Integer> entry : recomendados.entrySet()) {
                    System.out.println("- " + entry.getKey().getNomeLivro() + " (peso: " + entry.getValue() + ")");
                }
            } else {
                System.out.println("- NENHUMA RECOMENDAÇÃO DISPONÍVEL.");
            }

            System.out.println();
        }
    }

    /**
     * Algoritmo de Dijkstra para encontrar o caminho mais curto a partir de um livro
     * @param origem Livro de origem
     * @return Mapa com distancias minimas para todos os livros
     */
    public Map<Livro, Integer> dijkstra(Livro origem) {
        Map<Livro, Integer> distancias = new HashMap<>();
        PriorityQueue<LivroDistancia> fila = new PriorityQueue<>(Comparator.comparingInt(ld -> ld.distancia));
        Set<Livro> visitados = new HashSet<>();

        for (Livro livro : grafo.keySet()) {
            distancias.put(livro, Integer.MAX_VALUE);
        }

        distancias.put(origem, 0);
        fila.add(new LivroDistancia(origem, 0));

        while (!fila.isEmpty()) {
            LivroDistancia atual = fila.poll();
            Livro livroAtual = atual.livro;

            if (visitados.contains(livroAtual)) continue;
            visitados.add(livroAtual);

            Map<Livro, Integer> vizinhos = grafo.getOrDefault(livroAtual, new HashMap<>());

            for (Map.Entry<Livro, Integer> vizinho : vizinhos.entrySet()) {
                int novaDistancia = distancias.get(livroAtual) + vizinho.getValue();

                if (novaDistancia < distancias.get(vizinho.getKey())) {
                    distancias.put(vizinho.getKey(), novaDistancia);
                    fila.add(new LivroDistancia(vizinho.getKey(), novaDistancia));
                }
            }
        }

        return distancias;
    }

    /**
     * Remove um livro do grafo e todas suas recomendacoes
     * @param livro O livro a ser removido
     */
    public void removerLivro(Livro livro) {
        grafo.remove(livro);
        for (Map<Livro, Integer> conexoes : grafo.values()) {
            conexoes.remove(livro);
        }
    }

    private static class LivroDistancia {
        Livro livro;
        int distancia;

        public LivroDistancia(Livro livro, int distancia) {
            this.livro = livro;
            this.distancia = distancia;
        }
    }
}
