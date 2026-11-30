# 04. Métodos, parâmetros, sobrecarga e escopo

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

Métodos encapsulam comportamentos. Java passa argumentos por valor: para referências, o valor copiado é a referência, não o objeto. Sobrecarga varia a assinatura dos parâmetros.

## Como aplicar e boas práticas

Mantenha métodos pequenos e com responsabilidade única.

## Exemplo executável

```java
int soma = Math.addExact(3, 4);
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Crie métodos sobrecarregados para calcular áreas.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
