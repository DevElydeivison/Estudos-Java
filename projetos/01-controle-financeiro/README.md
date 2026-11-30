# Controle financeiro orientado a objetos

## Objetivo

Records, enum, encapsulamento, BigDecimal, lançamentos e saldo.

## Executar (Java 21+)

```bash
cd projetos/01-controle-financeiro
javac -d out src/Financeiro.java
java -cp out Financeiro
```

## Testar

```bash
javac -d out src/Financeiro.java test/FinanceiroTest.java
java -cp out FinanceiroTest
```

## Evoluções sugeridas

- Separar domínio, casos de uso e infraestrutura.
- Adicionar persistência e configuração por ambiente.
- Escrever testes para entradas inválidas, erros e limites.
- Medir cobertura e configurar pipeline de CI.

## Limitações desta versão

Projeto didático, sem autenticação, banco de dados ou implantação de produção. O projeto HTTP aceita texto puro no POST; a resposta é JSON.
