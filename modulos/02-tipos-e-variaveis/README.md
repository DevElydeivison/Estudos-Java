# 02. Tipos primitivos, referências e conversões

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

Java possui oito primitivos: byte, short, int, long, float, double, char e boolean. Strings são objetos imutáveis. Conversões estreitadoras exigem cast e podem perder dados.

## Como aplicar e boas práticas

Prefira long para contagens extensas, BigDecimal para dinheiro e evite comparar double por igualdade exata.

## Exemplo executável

```java
int idade = 25; double media = 8.5; String nome = "Ada";
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Demonstre overflow de int e explique por que ocorre.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
