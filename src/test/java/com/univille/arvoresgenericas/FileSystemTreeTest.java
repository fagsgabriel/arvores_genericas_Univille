package com.univille.arvoresgenericas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

import com.univille.arvoresgenericas.FileSystemTree.FSNode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Testes da classe {@link FileSystemTree} utilizando JUnit 5 e {@link TempDir}.
 *
 * <p>Os testes criam uma estrutura de diretórios real em disco (sem mocks):</p>
 *
 * <pre>
 * raiz/
 *   arquivo1.txt   (10 bytes)
 *   subpasta/
 *     arquivo2.txt (20 bytes)
 * </pre>
 */
class FileSystemTreeTest {

    private static final int TAMANHO_ARQUIVO_1 = 10;
    private static final int TAMANHO_ARQUIVO_2 = 20;

    /**
     * Cria um arquivo com a quantidade exata de bytes informada.
     *
     * @param path     caminho do arquivo a criar
     * @param tamanho  número de bytes a escrever
     * @throws IOException se ocorrer erro de escrita
     */
    private void criarArquivoComTamanho(Path path, int tamanho) throws IOException {
        byte[] conteudo = new byte[tamanho];
        Files.write(path, conteudo);
    }

    /**
     * Monta a estrutura "raiz" descrita na documentação da classe dentro do
     * diretório temporário informado.
     *
     * @param tempDir diretório temporário base
     * @return o diretório "raiz" criado
     * @throws IOException se ocorrer erro ao criar arquivos/diretórios
     */
    private File montarEstrutura(Path tempDir) throws IOException {
        Path raiz = tempDir.resolve("raiz");
        Files.createDirectory(raiz);

        criarArquivoComTamanho(raiz.resolve("arquivo1.txt"), TAMANHO_ARQUIVO_1);

        Path subpasta = raiz.resolve("subpasta");
        Files.createDirectory(subpasta);
        criarArquivoComTamanho(subpasta.resolve("arquivo2.txt"), TAMANHO_ARQUIVO_2);

        return raiz.toFile();
    }

    @Test
    @DisplayName("build() retorna FSNode com nome da raiz e filhos diretos esperados")
    void buildRetornaRaizComFilhosCorretos(@TempDir Path tempDir) throws IOException {
        File raiz = montarEstrutura(tempDir);

        FSNode node = FileSystemTree.build(raiz);

        assertNotNull(node);
        assertEquals("raiz", node.getName());
        assertEquals(2, node.getChildren().size());

        Set<String> nomesFilhos = new HashSet<>();
        for (FSNode child : node.getChildren()) {
            nomesFilhos.add(child.getName());
        }
        assertTrue(nomesFilhos.contains("arquivo1.txt"));
        assertTrue(nomesFilhos.contains("subpasta"));
    }

    @Test
    @DisplayName("totalSize() na raiz retorna a soma exata dos bytes (10 + 20 = 30)")
    void totalSizeRaizSomaTodosOsArquivos(@TempDir Path tempDir) throws IOException {
        File raiz = montarEstrutura(tempDir);

        FSNode node = FileSystemTree.build(raiz);

        assertEquals(TAMANHO_ARQUIVO_1 + TAMANHO_ARQUIVO_2, FileSystemTree.totalSize(node));
    }

    @Test
    @DisplayName("totalSize() em um nó de arquivo (folha) retorna o próprio tamanho")
    void totalSizeDeArquivoRetornaTamanhoProprio(@TempDir Path tempDir) throws IOException {
        File raiz = montarEstrutura(tempDir);

        FSNode node = FileSystemTree.build(raiz);

        FSNode arquivo1 = null;
        for (FSNode child : node.getChildren()) {
            if ("arquivo1.txt".equals(child.getName())) {
                arquivo1 = child;
            }
        }

        assertNotNull(arquivo1);
        assertTrue(arquivo1.isLeaf());
        assertEquals(TAMANHO_ARQUIVO_1, FileSystemTree.totalSize(arquivo1));
    }

    @Test
    @DisplayName("build() com caminho inexistente retorna null")
    void buildCaminhoInexistenteRetornaNull(@TempDir Path tempDir) {
        File inexistente = tempDir.resolve("nao-existe").toFile();

        assertNull(FileSystemTree.build(inexistente));
    }

    @Test
    @DisplayName("Pasta vazia tem totalSize() igual a 0")
    void totalSizePastaVaziaEhZero(@TempDir Path tempDir) throws IOException {
        Path vazia = tempDir.resolve("vazia");
        Files.createDirectory(vazia);

        FSNode node = FileSystemTree.build(vazia.toFile());

        assertNotNull(node);
        assertTrue(node.isLeaf());
        assertEquals(0L, FileSystemTree.totalSize(node));
    }
}
