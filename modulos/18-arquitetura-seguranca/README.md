# 18. SOLID, arquitetura, segurança e deploy

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

SOLID orienta responsabilidades e extensibilidade. Camadas isolam domínio, aplicação e infraestrutura. Segurança inclui validação, autorização, proteção de segredos e atualização de dependências.

## Como aplicar e boas práticas

Use configuração por ambiente e não versione segredos; adote CI e observabilidade.

## Exemplo executável

```java
java.util.Objects.requireNonNull("valor");
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Desenhe arquitetura de API com testes e persistência.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
