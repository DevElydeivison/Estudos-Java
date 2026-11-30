# 08. Collections, Map, Set e generics

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

List mantém ordem, Set impede duplicatas e Map associa chaves a valores. Generics fornecem segurança de tipos em compilação; type erasure remove grande parte da informação genérica em runtime.

## Como aplicar e boas práticas

Escolha estruturas conforme acesso, ordem e unicidade.

## Exemplo executável

```java
java.util.List<String> nomes = new java.util.ArrayList<>();
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Compare HashMap, TreeMap e LinkedHashMap.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
