# Árvores Genéricas

Implementação de **árvores genéricas (n-árias)** em Java, desenvolvida para a
disciplina de **Estrutura de Dados** do curso da **Univille**.

O projeto demonstra o uso de _generics_ para construir uma estrutura de árvore
reutilizável, com operações de cálculo de altura e percursos (pré-ordem e
pós-ordem), além de uma aplicação prática que modela um sistema de arquivos
real do disco como uma árvore.

## Componentes

### Classes de produção

- **`TreeNode<T>`** — nó genérico da árvore, contendo um dado e uma lista de filhos.
- **`GenericTree<T>`** — árvore genérica construída sobre `TreeNode<T>`, com
  `height()`, `preOrder()`, `postOrder()` e `getRoot()`. Suporta árvore vazia
  (construtor sem argumentos, com `height()` retornando `-1`).
- **`FileSystemTree`** — aplicação prática que constrói uma árvore a partir de um
  diretório real, calcula o tamanho total (pós-ordem, com memoização) e imprime a
  estrutura com indentação (pré-ordem).

### Classes de teste (JUnit 5)

- **`GenericTreeTest`** — testa altura (árvore vazia, com um nó e com múltiplos
  níveis) e a ordem correta dos percursos `preOrder`/`postOrder`.
- **`FileSystemTreeTest`** — usa `@TempDir` para criar uma estrutura de diretórios
  real em disco e testa `build()`, `totalSize()` (na raiz e em folhas), além de
  casos de borda.

Os testes cobrem casos de borda como **árvore vazia**, **pasta vazia** e
**caminho inexistente**.

## Requisitos

- **Java 17** (ou superior)

O Maven **não precisa estar instalado**: o projeto inclui o **Maven Wrapper**
(`mvnw` / `mvnw.cmd`), que baixa automaticamente a versão correta do Maven na
primeira execução.

## Como compilar

Na raiz do projeto, execute:

**Linux / macOS:**

```bash
./mvnw compile
```

**Windows:**

```bash
mvnw.cmd compile
```

## Como rodar os testes

Os testes são escritos com **JUnit 5**. Para executá-los:

**Linux / macOS:**

```bash
./mvnw test
```

**Windows:**

```bash
mvnw.cmd test
```

## Como executar o FileSystemTree

A classe `FileSystemTree` possui um método `main` que recebe um caminho como
argumento, constrói a árvore do diretório/arquivo informado e imprime a estrutura
com os tamanhos em bytes.

Primeiro, compile o projeto:

**Linux / macOS:**

```bash
./mvnw compile
```

**Windows:**

```bash
mvnw.cmd compile
```

Em seguida, execute informando o caminho desejado. Exemplos:

**Linux / macOS:**

```bash
java -cp target/classes com.univille.arvoresgenericas.FileSystemTree /home/usuario/documentos
```

**Windows:**

```bash
java -cp target/classes com.univille.arvoresgenericas.FileSystemTree "C:\Users\usuario\Documentos"
```

Exemplo de saída:

```
Documentos/ (15360 bytes)
    relatorio.pdf (10240 bytes)
    imagens/ (5120 bytes)
        foto.png (5120 bytes)
```

## Estrutura de pastas

```
arvores-genericas/
├── .mvn
│   └── wrapper
│       └── maven-wrapper.properties
├── mvnw
├── mvnw.cmd
├── pom.xml
├── README.md
└── src
    ├── main
    │   └── java
    │       └── com
    │           └── univille
    │               └── arvoresgenericas
    │                   ├── TreeNode.java
    │                   ├── GenericTree.java
    │                   └── FileSystemTree.java
    └── test
        └── java
            └── com
                └── univille
                    └── arvoresgenericas
                        ├── GenericTreeTest.java
                        └── FileSystemTreeTest.java
```
