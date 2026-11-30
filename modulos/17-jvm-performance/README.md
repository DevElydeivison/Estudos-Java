# 17. Memória, garbage collector e profiling

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

A JVM gerencia heap, stack e coleta de lixo. Performance depende de carga real, aquecimento JIT e alocações. JFR e ferramentas de profiling ajudam a localizar gargalos.

## Como aplicar e boas práticas

Meça antes de otimizar e use benchmarks adequados como JMH.

## Exemplo executável

```java
Runtime rt = Runtime.getRuntime(); long livre = rt.freeMemory();
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Investigue consumo de memória de uma aplicação.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
