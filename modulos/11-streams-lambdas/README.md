# 11. Lambdas, Optional e Stream API

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

Streams descrevem pipelines de operações lazy, com uma operação terminal que executa o processamento. map transforma, filter seleciona e collect agrega. Optional representa ausência, não substitui todas as referências.

## Como aplicar e boas práticas

Evite efeitos colaterais em streams; considere loops para lógica complexa.

## Exemplo executável

```java
long pares = java.util.stream.IntStream.rangeClosed(1, 10).filter(n -> n % 2 == 0).count();
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Calcule total de pedidos agrupados por cliente.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
