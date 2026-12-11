# 🗳️ Calculadora de Obrigatoriedade Eleitoral (Java)

Aplicação desenvolvida em **Java** que calcula a idade atual do usuário a partir do ano de nascimento e verifica a sua situação perante a legislação eleitoral brasileira (voto proibido, facultativo ou obrigatório).

O repositório conta com duas implementações: uma executada diretamente via **terminal (CLI)** e outra com **interface gráfica (GUI)** construída com Java Swing.

---

## 📋 Regras de Negócio Aplicadas

Com base na Constituição Federal do Brasil e utilizando o ano corrente de forma dinâmica (`java.time.LocalDate`), o sistema classifica a situação do cidadão nas seguintes faixas:

* **Ano no futuro (`idade < 0`):** Entrada inválida.
* **Menor de 16 anos (`idade < 16`):** Não pode votar.
* **Entre 16 e 17 anos ou a partir de 70 anos (`16 <= idade <= 17` ou `idade >= 70`):** Voto facultativo.
* **Entre 18 e 69 anos (`18 <= idade < 70`):** Voto obrigatório.

---

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java (JDK 17+)
* **Bibliotecas Nativas:**
  * `java.time.LocalDate` (obtenção dinâmica do ano atual)
  * `java.util.Scanner` (entrada de dados na versão console)
  * `javax.swing` (componentes visuais na versão gráfica)

---

## 📂 Estrutura do Projeto

ObrigatoriedadeEleitoral/
├── src/
│   ├── ObrigatoriedadeEleitoral.java         # Versão em linha de comando (Console)
│   └── ObrigatoriedadeEleitoralGrafica.java  # Versão com interface gráfica (Swing)
└── README.md

## Autor

**Davi Luisello Leão Dias Vianna**  
Estudante de Engenharia de Software na Universidade de Brasília (UnB — FCTE)

* **LinkedIn:** [linkedin.com/in/davi-luisello-77a7093a9](https://www.linkedin.com/in/davi-luisello-77a7093a9/)
* **GitHub:** [github.com/DaviLuisello](https://github.com/DaviLuisello)
* **E-mail:** davileaovianna@gmail.com