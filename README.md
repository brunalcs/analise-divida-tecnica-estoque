# Sistema de Estoque – Análise e Quitação de Dívida Técnica

## 📌 Descrição

Este repositório apresenta a análise de dívidas técnicas identificadas em um sistema de estoque, bem como as decisões de priorização e as melhorias implementadas com foco na qualidade do código.

---

## ⚠️ Dívidas Técnicas Identificadas

Durante a análise, foram encontradas diversas dívidas técnicas que impactavam a manutenibilidade, robustez e evolução do sistema.

Dentre elas, destacam-se:

* **D2 – Duplicação de lógica de cálculo de desconto**
* **D3 – Ausência de validação de entrada de dados**

---

## ✅ Dívidas Quitadas

### D2 – Duplicação de lógica

A duplicação da lógica de cálculo de desconto apresentava alto impacto e altos juros técnicos, pois aumentava o risco de inconsistências no sistema.

**Solução aplicada:**
A lógica foi centralizada, eliminando redundâncias e melhorando a manutenibilidade do código.

---

### D3 – Validação de entrada

A ausência de validação de entrada poderia causar falhas em tempo de execução, comprometendo a confiabilidade do sistema.

**Solução aplicada:**
Foram implementadas validações para garantir que os dados inseridos estejam no formato correto, aumentando a robustez e prevenindo erros.

---

## 📊 Impactos das Melhorias

As correções realizadas trouxeram os seguintes benefícios:

* Redução de inconsistências no sistema
* Aumento da robustez e confiabilidade
* Melhoria na legibilidade e organização do código
* Facilidade de manutenção e evolução futura

---

## 🧠 Lições Aprendidas

A atividade permitiu compreender que a dívida técnica deve ser gerenciada de forma estratégica. Nem todas as dívidas precisam ser quitadas imediatamente, sendo essencial avaliar impacto, esforço e risco.

Além disso, reforçou-se a importância de boas práticas desde o início do desenvolvimento, evitando acúmulo de problemas futuros.

---

## 👩‍💻 Tecnologias Utilizadas

* Java
* Git/GitHub

---


