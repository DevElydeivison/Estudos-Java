# 13. Testes unitários, integração e TDD

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

Testes unitários verificam comportamento isolado. Testes de integração validam interações com banco, arquivos ou rede. TDD alterna falha, implementação mínima e refatoração.

## Como aplicar e boas práticas

Organize testes com Arrange, Act, Assert e casos de borda.

## Exemplo executável

```java
if (2 + 2 != 4) throw new AssertionError("Falha");
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Projete testes para uma calculadora de descontos.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
