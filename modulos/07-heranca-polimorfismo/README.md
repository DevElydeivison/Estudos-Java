# 07. Herança, interfaces e polimorfismo

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

Interfaces definem contratos; classes abstratas compartilham comportamento. Polimorfismo permite tratar implementações por uma abstração. Composição costuma reduzir acoplamento em relação à herança.

## Como aplicar e boas práticas

Use @Override e prefira interfaces pequenas.

## Exemplo executável

```java
Runnable tarefa = () -> System.out.println("Executando");
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Modele diferentes meios de pagamento por interface.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
