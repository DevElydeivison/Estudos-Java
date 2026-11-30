# 14. Threads, executores e sincronização

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

Threads permitem tarefas concorrentes, mas acesso compartilhado pode causar race conditions. synchronized e tipos atômicos coordenam atualizações. ExecutorService gerencia tarefas; virtual threads ajudam cargas bloqueantes de alta concorrência.

## Como aplicar e boas práticas

Evite deadlocks e proteja invariantes; encerre executores adequadamente.

## Exemplo executável

```java
java.util.concurrent.atomic.AtomicInteger contador = new java.util.concurrent.atomic.AtomicInteger();
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Compare contador inseguro e AtomicInteger.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
