# 16. HTTP, REST, JSON e integração

## Objetivos de aprendizagem

- Compreender os conceitos e o vocabulário deste módulo.
- Executar e modificar o exemplo fornecido.
- Identificar limites, casos de borda e escolhas de projeto.

## Teoria

HTTP define métodos, cabeçalhos e códigos de status. REST é um estilo arquitetural. HttpClient do JDK permite requisições; JSON requer serialização/parsing confiáveis por biblioteca ou lógica específica.

## Como aplicar e boas práticas

Configure timeouts e valide payloads; não exponha credenciais.

## Exemplo executável

```java
java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();
```

O exemplo está em `Exemplo.java`, dentro do método `main`. Compile com `javac Exemplo.java` e execute `java Exemplo` nesta pasta.

## Análise e perguntas de revisão

1. Qual problema este recurso resolve e qual é sua alternativa?
2. Que falhas podem ocorrer com entradas inválidas ou valores extremos?
3. Como escrever um teste que demonstre o comportamento correto?

## Desafio de aprofundamento

Consuma API com timeout e tratamento de status.

## Leituras oficiais

- [Documentação Java SE](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Dev.java](https://dev.java/learn/)
