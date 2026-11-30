# 10. Arquivos, Paths e NIO.2

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

java.nio.file oferece Path, Files e streams para leitura e escrita. Charsets evitam ambiguidades de codificação. Trate erros de I/O e evite confiar em caminhos fornecidos por usuários.

## Como aplicar e boas práticas

Use UTF-8 explicitamente quando necessário e limite tamanho de arquivos.

## Exemplo executável

```java
java.nio.file.Path caminho = java.nio.file.Path.of("dados.txt");
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Implemente importação CSV validando linhas.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
