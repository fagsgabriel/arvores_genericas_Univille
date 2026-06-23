package com.univille.arvoresgenericas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Testes da classe {@link GenericTree} utilizando JUnit 5.
 *
 * <p>O caso de teste principal usa a árvore do artigo:</p>
 *
 * <pre>
 *         A
 *       / | \
 *      B  C  D
 *     / \     \
 *    E   F     G
 * </pre>
 */
class GenericTreeTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    void redirectSystemOut() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreSystemOut() {
        System.setOut(originalOut);
    }

    /**
     * Monta a árvore do artigo (raiz A, filhos B, C, D; B tem filhos E, F;
     * D tem filho G).
     *
     * @return a árvore montada
     */
    private GenericTree<String> buildArticleTree() {
        GenericTree<String> tree = new GenericTree<>("A");
        TreeNode<String> root = tree.getRoot();

        TreeNode<String> b = new TreeNode<>("B");
        TreeNode<String> c = new TreeNode<>("C");
        TreeNode<String> d = new TreeNode<>("D");
        root.addChild(b);
        root.addChild(c);
        root.addChild(d);

        b.addChild(new TreeNode<>("E"));
        b.addChild(new TreeNode<>("F"));
        d.addChild(new TreeNode<>("G"));

        return tree;
    }

    /**
     * Normaliza a saída capturada do console em uma string única separada por
     * vírgulas, ignorando diferenças de quebra de linha entre sistemas.
     *
     * @return os elementos impressos separados por ", "
     */
    private String capturedAsCsv() {
        return outContent.toString()
                .replace("\r\n", "\n")
                .trim()
                .replace("\n", ", ");
    }

    @Test
    @DisplayName("Altura de árvore com um único nó deve ser 0")
    void heightSingleNode() {
        GenericTree<String> tree = new GenericTree<>("A");
        assertEquals(0, tree.height());
    }

    @Test
    @DisplayName("Árvore 'vazia' (raiz com dado nulo) deve ter altura 0 e raiz existente")
    void heightEmptyTree() {
        GenericTree<String> tree = new GenericTree<>(null);
        assertNotNull(tree.getRoot());
        assertEquals(0, tree.height());
    }

    @Test
    @DisplayName("Altura da árvore com múltiplos níveis deve ser 2")
    void heightMultipleLevels() {
        GenericTree<String> tree = buildArticleTree();
        assertEquals(2, tree.height());
    }

    @Test
    @DisplayName("preOrder deve visitar os nós na ordem A, B, E, F, C, D, G")
    void preOrderTraversal() {
        GenericTree<String> tree = buildArticleTree();
        tree.preOrder();
        assertEquals("A, B, E, F, C, D, G", capturedAsCsv());
    }

    @Test
    @DisplayName("postOrder deve visitar os nós na ordem E, F, B, C, G, D, A")
    void postOrderTraversal() {
        GenericTree<String> tree = buildArticleTree();
        tree.postOrder();
        assertEquals("E, F, B, C, G, D, A", capturedAsCsv());
    }
}
