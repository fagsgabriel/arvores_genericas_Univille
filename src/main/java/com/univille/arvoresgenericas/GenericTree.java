package com.univille.arvoresgenericas;

/**
 * Árvore n-ária genérica construída sobre {@link TreeNode}.
 *
 * <p>A árvore mantém uma referência para o nó raiz e oferece operações de
 * cálculo de altura e percursos em pré-ordem e pós-ordem.</p>
 *
 * @param <T> o tipo do dado armazenado nos nós da árvore
 */
public class GenericTree<T> {

    /** Nó raiz da árvore. */
    private TreeNode<T> root;

    /**
     * Cria uma nova árvore com um nó raiz contendo o dado informado.
     *
     * @param rootData o dado a ser armazenado no nó raiz
     */
    public GenericTree(T rootData) {
        this.root = new TreeNode<>(rootData);
    }

    /**
     * Cria uma árvore vazia, sem nó raiz ({@code root == null}).
     */
    public GenericTree() {
        this.root = null;
    }

    /**
     * Retorna o nó raiz da árvore.
     *
     * @return o nó raiz
     */
    public TreeNode<T> getRoot() {
        return this.root;
    }

    /**
     * Calcula a altura da árvore recursivamente.
     *
     * <p>A altura é definida como o número de arestas no caminho mais longo
     * da raiz até a folha mais profunda. Uma árvore com apenas a raiz possui
     * altura 0 e uma árvore vazia ({@code root == null}) possui altura -1.</p>
     *
     * <p><b>Complexidade:</b> O(n), onde n é o número de nós da árvore, pois
     * cada nó é visitado exatamente uma vez.</p>
     *
     * @return a altura da árvore, ou -1 se a árvore estiver vazia
     */
    public int height() {
        if (this.root == null) {
            return -1;
        }
        return height(this.root);
    }

    /**
     * Calcula recursivamente a altura da subárvore enraizada no nó informado.
     *
     * <p><b>Complexidade:</b> O(n), pois visita cada nó da subárvore uma vez.</p>
     *
     * @param node o nó raiz da subárvore
     * @return a altura da subárvore enraizada em {@code node}
     */
    private int height(TreeNode<T> node) {
        if (node.isLeaf()) {
            return 0;
        }
        int maxChildHeight = 0;
        for (TreeNode<T> child : node.getChildren()) {
            maxChildHeight = Math.max(maxChildHeight, height(child));
        }
        return maxChildHeight + 1;
    }

    /**
     * Imprime os elementos da árvore no console em percurso pré-ordem
     * (visita o nó antes de seus filhos).
     *
     * <p>Se a árvore estiver vazia ({@code root == null}), nada é impresso.</p>
     *
     * <p><b>Complexidade:</b> O(n), onde n é o número de nós da árvore, pois
     * cada nó é visitado e impresso exatamente uma vez.</p>
     */
    public void preOrder() {
        if (this.root == null) {
            return;
        }
        preOrder(this.root);
    }

    /**
     * Percorre recursivamente a subárvore em pré-ordem, imprimindo cada dado.
     *
     * <p><b>Complexidade:</b> O(n), pois visita cada nó da subárvore uma vez.</p>
     *
     * @param node o nó raiz da subárvore a ser percorrida
     */
    private void preOrder(TreeNode<T> node) {
        System.out.println(node.getData());
        for (TreeNode<T> child : node.getChildren()) {
            preOrder(child);
        }
    }

    /**
     * Imprime os elementos da árvore no console em percurso pós-ordem
     * (visita os filhos antes do nó).
     *
     * <p>Se a árvore estiver vazia ({@code root == null}), nada é impresso.</p>
     *
     * <p><b>Complexidade:</b> O(n), onde n é o número de nós da árvore, pois
     * cada nó é visitado e impresso exatamente uma vez.</p>
     */
    public void postOrder() {
        if (this.root == null) {
            return;
        }
        postOrder(this.root);
    }

    /**
     * Percorre recursivamente a subárvore em pós-ordem, imprimindo cada dado.
     *
     * <p><b>Complexidade:</b> O(n), pois visita cada nó da subárvore uma vez.</p>
     *
     * @param node o nó raiz da subárvore a ser percorrida
     */
    private void postOrder(TreeNode<T> node) {
        for (TreeNode<T> child : node.getChildren()) {
            postOrder(child);
        }
        System.out.println(node.getData());
    }
}
