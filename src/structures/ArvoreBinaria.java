package structures;

import java.util.function.Consumer;

/**
 * Implementação Genérica de uma Árvore Binária de Busca.
 * @param <T> Tipo dos dados armazenados (deve ser Comparável)
 */
public class ArvoreBinaria<T extends Comparable<T>> {

    private class Node {
        T valor;
        Node esquerda, direita;

        Node(T valor) {
            this.valor = valor;
        }
    }

    private Node raiz;

    public void inserir(T valor) {
        raiz = inserirRecursivo(raiz, valor);
    }

    private Node inserirRecursivo(Node atual, T valor) {
        if (atual == null) {
            return new Node(valor);
        }

        if (valor.compareTo(atual.valor) < 0) {
            atual.esquerda = inserirRecursivo(atual.esquerda, valor);
        } else if (valor.compareTo(atual.valor) > 0) {
            atual.direita = inserirRecursivo(atual.direita, valor);
        }
        // Se for igual, não insere (conjunto único) ou insere à direita (multiconjunto).
        // Aqui ignoraremos duplicatas para simplificar.
        return atual;
    }

    /**
     * Percorre a árvore In-Order e aplica uma ação para cada elemento.
     * @param acao Consumer funcional que recebe o valor do nó.
     */
    public void percorrerInOrder(Consumer<T> acao) {
        percorrerInOrderRecursivo(raiz, acao);
    }

    private void percorrerInOrderRecursivo(Node node, Consumer<T> acao) {
        if (node != null) {
            percorrerInOrderRecursivo(node.esquerda, acao);
            acao.accept(node.valor); // Executa a ação no nó atual
            percorrerInOrderRecursivo(node.direita, acao);
        }
    }

    /**
     * Requisito: Método genérico extra (encontrar mínimo).
     */
    public T encontrarMinimo() {
        if (raiz == null) return null;
        return encontrarMinimoRecursivo(raiz);
    }

    private T encontrarMinimoRecursivo(Node node) {
        return node.esquerda == null ? node.valor : encontrarMinimoRecursivo(node.esquerda);
    }

    /**
     * Imprime a estrutura visual da árvore no console (formato horizontal).
     * A raiz fica à esquerda, subárvore direita em cima e esquerda em baixo.
     */
    public void imprimirEstrutura() {
        if (raiz == null) {
            System.out.println("(Árvore vazia)");
            return;
        }
        imprimirEstruturaRecursivo(raiz, 0);
    }

    private void imprimirEstruturaRecursivo(Node node, int nivel) {
        if (node == null) {
            return;
        }

        // Vai para a direita primeiro
        imprimirEstruturaRecursivo(node.direita, nivel + 1);

        // Imprime o nó com indentação baseada no nível
        for (int i = 0; i < nivel; i++) {
            System.out.print("      ");
        }
        System.out.println(node.valor);

        // Vai para a esquerda (parte inferior visual)
        imprimirEstruturaRecursivo(node.esquerda, nivel + 1);
    }
}