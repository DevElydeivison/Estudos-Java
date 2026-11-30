# 01. JDK, JRE, JVM e compilação

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

O JDK contém o compilador javac e ferramentas de desenvolvimento. A JVM executa bytecode, possibilitando portabilidade entre sistemas. O JRE é o ambiente de execução; nas versões modernas normalmente é distribuído junto ao runtime escolhido.

## Como aplicar e boas práticas

Compile com javac e execute com java. O nome do arquivo público deve corresponder à classe pública.

## Exemplo executável

```java
System.out.println("Olá, Java!");
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Explique a diferença entre código-fonte, bytecode e execução na JVM.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
