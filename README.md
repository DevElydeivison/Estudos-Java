# ☕ Java — Do Básico ao Avançado

![Java](https://img.shields.io/badge/Java-21-orange) ![Exercícios](https://img.shields.io/badge/exercícios-45-blue) ![Licença](https://img.shields.io/badge/licença-MIT-green)

Repositório educacional em **português**, organizado para acompanhar o aprendizado de Java da instalação do JDK à construção de aplicações com orientação a objetos, concorrência, HTTP e boas práticas.

> **Escopo:** trilha ampla e prática, não documentação exaustiva da linguagem. Os exercícios trazem uma solução de referência que deve ser expandida com testes de casos de borda.

## 📚 Conteúdo

| Trilha | Módulos |
|---|---|
| Fundamentos | 01 Ambiente e JVM · 02 Tipos · 03 Controle · 04 Métodos · 05 Arrays e Strings |
| Orientação a objetos | 06 Classes · 07 Herança e Interfaces · 08 Collections e Generics |
| Aplicações | 09 Exceções · 10 NIO · 11 Streams · 12 Datas e BigDecimal · 13 Testes |
| Avançado | 14 Concorrência · 15 JDBC · 16 HTTP · 17 JVM e performance · 18 Arquitetura e segurança |

Cada módulo inclui teoria, exemplo Java executável, revisão e desafio de aprofundamento.

## 🧩 Exercícios

- **15 iniciantes:** sintaxe, loops, strings e arrays.
- **15 intermediários:** coleções, streams, datas, agrupamentos e matrizes.
- **15 avançados:** algoritmos, estruturas de dados, concorrência e programação dinâmica.

Cada pasta tem `ENUNCIADO.md` e `Solucao.java` em separado. As soluções são pontos de partida, não cobrem todas as extensões de robustez sugeridas nos enunciados.

## 🚀 Projetos

1. [Controle financeiro](projetos/01-controle-financeiro) — BigDecimal, records e regras de negócio.
2. [Biblioteca CLI](projetos/02-biblioteca-cli) — catálogo, empréstimos e coleções.
3. [API HTTP de tarefas](projetos/03-api-http-tarefas) — servidor HTTP do JDK, GET e POST, testes de integração.

## ⚙️ Pré-requisitos

Instale **JDK 21 ou superior**. Confirme com `java -version` e `javac -version`. Não é necessário Maven ou Gradle para os exemplos e projetos deste repositório.

```bash
# Exemplo de um módulo
cd modulos/01-ambiente-jdk-jvm
javac Exemplo.java
java Exemplo

# Na raiz: compilar e executar os exemplos, soluções e testes
bash scripts/verificar.sh
```

No Windows, execute o script no Git Bash ou WSL; alternativamente, use `javac` e `java` diretamente em cada pasta.

## 🗺️ Organização

```text
modulos/             18 aulas, com README e Exemplo.java
exercicios/          iniciante, intermediario e avancado (15 cada)
projetos/            3 aplicações com código e testes
scripts/             verificação automática
GLOSSARIO.md         vocabulário técnico
ROADMAP.md           plano de 18 semanas
CONTRIBUTING.md      guia de contribuição
LICENSE              MIT
```

## 🧪 Testes e qualidade

`bash scripts/verificar.sh` compila e executa 18 exemplos, 45 soluções e três testes de projeto. Os testes são executáveis Java sem dependências externas. A suíte é introdutória e não substitui testes completos de unidade, integração, segurança e performance.

## 📖 Referências

- [Dev.java — aprendizagem oficial](https://dev.java/learn/)
- [Java SE 21 API](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Java Language Specification](https://docs.oracle.com/javase/specs/jls/se21/html/index.html)
- [OWASP Cheat Sheet Series](https://cheatsheetseries.owasp.org/)

## 👨‍💻 Autor

**Elydeivison Cesar** — estudante de Ciência da Computação e desenvolvedor em formação.

- [GitHub](https://github.com/DevElydeivison)
- [Portfólio](https://portfolioelydeivison.vercel.app/)
- [LinkedIn](https://www.linkedin.com/in/elydeivisoncesar/)

Material de estudo e portfólio. Licença MIT.
