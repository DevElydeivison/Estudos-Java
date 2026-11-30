# 03. Operadores, decisões e loops

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

Operadores aritméticos, relacionais e lógicos compõem expressões. if, switch e loops controlam o fluxo. && e || avaliam em curto-circuito.

## Como aplicar e boas práticas

Use switch expression para produzir valores; evite laços infinitos e verifique limites.

## Exemplo executável

```java
int n = 7; String tipo = n % 2 == 0 ? "par" : "ímpar";
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Escreva uma tabela de multiplicação com for e while.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
