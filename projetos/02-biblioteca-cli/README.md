# Biblioteca e regras de empréstimo

## Objetivo

Coleções, Map, Set, invariantes, cadastro e empréstimos.

## Executar (Java 21+)

```bash
cd projetos/02-biblioteca-cli
javac -d out src/Biblioteca.java
java -cp out Biblioteca
```

## Testar

```bash
javac -d out src/Biblioteca.java test/BibliotecaTest.java
java -cp out BibliotecaTest
```

## Evoluções sugeridas

- Separar domínio, casos de uso e infraestrutura.
- Adicionar persistência e configuração por ambiente.
- Escrever testes para entradas inválidas, erros e limites.
- Medir cobertura e configurar pipeline de CI.

## Limitações desta versão

Projeto didático, sem autenticação, banco de dados ou implantação de produção. O projeto HTTP aceita texto puro no POST; a resposta é JSON.
