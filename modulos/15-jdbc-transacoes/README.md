# 15. JDBC, SQL e transações

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

JDBC conecta aplicações a bancos relacionais por drivers. PreparedStatement parametriza valores, reduzindo risco de SQL injection. Transações agrupam operações com commit ou rollback.

## Como aplicar e boas práticas

Nunca concatene entradas de usuários em SQL; feche recursos e trate falhas.

## Exemplo executável

```java
String sql = "SELECT nome FROM clientes WHERE id = ?";
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Implemente transferência entre contas em uma transação.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
