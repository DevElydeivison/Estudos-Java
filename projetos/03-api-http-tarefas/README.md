# API HTTP de tarefas com JDK

## Objetivo

GET /tarefas e POST /tarefas (corpo text/plain), validação, status HTTP e concorrência.

## Executar (Java 21+)

```bash
cd projetos/03-api-http-tarefas
javac -d out src/ServidorTarefas.java
java -cp out ServidorTarefas
```

## Testar

```bash
javac -d out src/ServidorTarefas.java test/ServidorTarefasTest.java
java -cp out ServidorTarefasTest
```

## Evoluções sugeridas

- Separar domínio, casos de uso e infraestrutura.
- Adicionar persistência e configuração por ambiente.
- Escrever testes para entradas inválidas, erros e limites.
- Medir cobertura e configurar pipeline de CI.

## Limitações desta versão

Projeto didático, sem autenticação, banco de dados ou implantação de produção. O projeto HTTP aceita texto puro no POST; a resposta é JSON.
