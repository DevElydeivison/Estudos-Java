# 06. Classes, objetos, encapsulamento

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

Objetos combinam estado e comportamento. Construtores estabelecem invariantes; private protege campos e métodos públicos expõem operações seguras.

## Como aplicar e boas práticas

Evite setters indiscriminados; valide regras no construtor.

## Exemplo executável

```java
record Pessoa(String nome, int idade) {}
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Modele uma conta bancária que não aceite saldo negativo.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
