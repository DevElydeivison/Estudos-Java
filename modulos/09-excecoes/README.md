# 09. Exceções e tratamento de erros

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

Exceções checked exigem tratamento ou declaração; unchecked derivam de RuntimeException. try-with-resources fecha recursos AutoCloseable mesmo em falhas.

## Como aplicar e boas práticas

Não engula exceções silenciosamente; preserve a causa e use mensagens úteis.

## Exemplo executável

```java
try { Integer.parseInt("12"); } catch (NumberFormatException e) { System.err.println(e.getMessage()); }
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Crie exceção de domínio para saque inválido.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
