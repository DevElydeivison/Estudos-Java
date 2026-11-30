# 05. Arrays, String e StringBuilder

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

Arrays possuem tamanho fixo. String é imutável; concatenação repetida em loops pode ser custosa. StringBuilder permite montagem mutável de textos.

## Como aplicar e boas práticas

Use equals para conteúdo de Strings e Arrays.equals para comparar arrays.

## Exemplo executável

```java
String texto = " Java ".trim().toUpperCase();
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Inverta uma string preservando a ordem de code points Unicode.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
