package com.univille.arvoresgenericas;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Aplicação prática de árvore genérica: representa um sistema de arquivos.
 *
 * <p>A árvore é construída a partir de um diretório real do disco, onde cada
 * nó representa um arquivo ou diretório. O tamanho total de um diretório é
 * calculado em pós-ordem (somando o tamanho dos filhos antes do próprio nó) e
 * a impressão da árvore é feita em pré-ordem (o nó antes de seus filhos).</p>
 */
public class FileSystemTree {

    /**
     * Nó da árvore de sistema de arquivos.
     *
     * <p>Representa um arquivo (sem filhos) ou um diretório (com uma lista de
     * filhos). Para arquivos, {@code size} é o tamanho em bytes; para
     * diretórios, o tamanho próprio é 0 e o total é calculado recursivamente.</p>
     */
    public static class FSNode {

        /** Nome do arquivo ou diretório. */
        private final String name;

        /** Tamanho próprio do nó em bytes (0 para diretórios). */
        private final long size;

        /** Lista de nós filhos (vazia para arquivos). */
        private final List<FSNode> children;

        /**
         * Tamanho total (próprio + subárvore) memoizado. O valor {@code -1}
         * indica que o total ainda não foi calculado.
         */
        private long computedSize = -1L;

        /**
         * Cria um novo nó com o nome e o tamanho informados.
         *
         * @param name nome do arquivo ou diretório
         * @param size tamanho próprio em bytes
         */
        public FSNode(String name, long size) {
            this.name = name;
            this.size = size;
            this.children = new ArrayList<>();
        }

        /**
         * Retorna o nome do nó.
         *
         * @return o nome do arquivo ou diretório
         */
        public String getName() {
            return this.name;
        }

        /**
         * Retorna o tamanho próprio do nó em bytes.
         *
         * @return o tamanho próprio em bytes
         */
        public long getSize() {
            return this.size;
        }

        /**
         * Retorna a lista de nós filhos.
         *
         * @return a lista de filhos
         */
        public List<FSNode> getChildren() {
            return this.children;
        }

        /**
         * Adiciona um nó filho a este nó.
         *
         * @param child o nó filho a ser adicionado
         */
        public void addChild(FSNode child) {
            this.children.add(child);
        }

        /**
         * Indica se este nó é uma folha (arquivo sem filhos).
         *
         * @return {@code true} se o nó não possui filhos; {@code false} caso contrário
         */
        public boolean isLeaf() {
            return this.children.isEmpty();
        }
    }

    /**
     * Constrói recursivamente a árvore de sistema de arquivos a partir de um
     * arquivo ou diretório real.
     *
     * <p>Para diretórios, percorre o conteúdo e cria um filho para cada item.
     * Para arquivos, cria um nó folha com o tamanho do arquivo.</p>
     *
     * @param file o arquivo ou diretório de origem
     * @return o nó raiz da árvore correspondente, ou {@code null} se {@code file}
     *         for {@code null} ou não existir
     */
    public static FSNode build(File file) {
        if (file == null || !file.exists()) {
            return null;
        }

        if (file.isDirectory()) {
            FSNode node = new FSNode(file.getName(), 0L);
            File[] entries = file.listFiles();
            if (entries != null) {
                for (File entry : entries) {
                    FSNode child = build(entry);
                    if (child != null) {
                        node.addChild(child);
                    }
                }
            }
            return node;
        }

        return new FSNode(file.getName(), file.length());
    }

    /**
     * Calcula o tamanho total de um nó usando percurso em pós-ordem.
     *
     * <p>Os tamanhos dos filhos são somados antes de adicionar o tamanho
     * próprio do nó, caracterizando o percurso em pós-ordem. O resultado é
     * memoizado no campo {@code computedSize} de cada nó, de modo que cada nó
     * tem seu tamanho calculado apenas uma vez. Chamadas subsequentes para o
     * mesmo nó retornam o valor em cache em tempo O(1), tornando o cálculo de
     * toda a árvore O(n) no total.</p>
     *
     * @param node o nó cuja soma de tamanhos será calculada
     * @return o tamanho total em bytes do nó e de toda a sua subárvore;
     *         0 se {@code node} for {@code null}
     */
    public static long totalSize(FSNode node) {
        if (node == null) {
            return 0L;
        }
        if (node.computedSize >= 0L) {
            return node.computedSize;
        }
        long total = 0L;
        for (FSNode child : node.getChildren()) {
            total += totalSize(child);
        }
        node.computedSize = total + node.getSize();
        return node.computedSize;
    }

    /**
     * Imprime a árvore no console usando percurso em pré-ordem, com indentação
     * crescente por nível e o tamanho total de cada nó.
     *
     * <p>O nó é impresso antes de seus filhos, caracterizando o percurso em
     * pré-ordem. O tamanho total exibido é obtido via {@link #totalSize(FSNode)},
     * que memoiza o resultado: a primeira chamada (na raiz) calcula a árvore
     * inteira em O(n) e as demais reaproveitam o valor em cache, mantendo a
     * impressão completa em O(n).</p>
     *
     * @param node   o nó a ser impresso
     * @param indent o prefixo de indentação para o nível atual
     */
    public static void print(FSNode node, String indent) {
        if (node == null) {
            return;
        }
        String suffix = node.isLeaf() ? "" : "/";
        System.out.println(indent + node.getName() + suffix + " (" + totalSize(node) + " bytes)");
        for (FSNode child : node.getChildren()) {
            print(child, indent + "    ");
        }
    }

    /**
     * Ponto de entrada da aplicação. Recebe um caminho como argumento, constrói
     * a árvore do sistema de arquivos correspondente e a imprime com os tamanhos.
     *
     * @param args argumentos de linha de comando; {@code args[0]} deve conter o
     *             caminho do diretório ou arquivo a ser analisado
     */
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Uso: java FileSystemTree <caminho>");
            return;
        }

        File file = new File(args[0]);
        FSNode root = build(file);

        if (root == null) {
            System.out.println("Caminho inexistente: " + args[0]);
            return;
        }

        print(root, "");
    }
}
