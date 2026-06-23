package com.univille.arvoresgenericas;

import java.util.ArrayList;
import java.util.List;

/**
 * Nó genérico de uma árvore n-ária.
 *
 * <p>Cada nó armazena um valor do tipo {@code T} e mantém uma lista de
 * nós filhos, permitindo que cada nó tenha um número arbitrário de filhos.</p>
 *
 * @param <T> o tipo do dado armazenado no nó
 */
public class TreeNode<T> {

    /** Dado armazenado neste nó. */
    private T data;

    /** Lista de nós filhos deste nó. */
    private List<TreeNode<T>> children;

    /**
     * Cria um novo nó com o dado informado e sem filhos.
     *
     * @param data o dado a ser armazenado no nó
     */
    public TreeNode(T data) {
        this.data = data;
        this.children = new ArrayList<>();
    }

    /**
     * Adiciona um nó filho a este nó.
     *
     * @param child o nó filho a ser adicionado
     */
    public void addChild(TreeNode<T> child) {
        this.children.add(child);
    }

    /**
     * Retorna o dado armazenado neste nó.
     *
     * @return o dado do nó
     */
    public T getData() {
        return this.data;
    }

    /**
     * Retorna a lista de nós filhos deste nó.
     *
     * @return a lista de filhos do nó
     */
    public List<TreeNode<T>> getChildren() {
        return this.children;
    }

    /**
     * Indica se este nó é uma folha, ou seja, se não possui filhos.
     *
     * @return {@code true} se o nó não possui filhos; {@code false} caso contrário
     */
    public boolean isLeaf() {
        return this.children.isEmpty();
    }
}
