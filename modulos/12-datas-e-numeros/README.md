# 12. java.time, BigDecimal e formatação

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

LocalDate não possui fuso; Instant representa um instante UTC; ZonedDateTime associa zona. BigDecimal permite cálculos decimais previsíveis, desde que construído com String ou valueOf.

## Como aplicar e boas práticas

Defina rounding mode em divisões e normalize zonas na fronteira da aplicação.

## Exemplo executável

```java
java.time.LocalDate hoje = java.time.LocalDate.now();
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Calcule juros compostos com BigDecimal.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
