# 🎓 Sistema de Gestão Escolar

Projeto Integrado De modelagem de dados desenvolvido durante o curso de Análise e Desenvolvimento de Sistemas, aplicando conhecimentos de Modelagem de Dados, Banco de Dados Relacional, Business Intelligence e Desenvolvimento Back-end Java.

ALUNOS:

Nome: MATEUS NASCIMENTO SILVA RA: 26001755 
Nome: VINICIUS CIBUIN RA: 26001804 

## 📌 Sobre o projeto

O Sistema de Gestão Escolar foi desenvolvido com o objetivo de centralizar informações acadêmicas e administrativas, permitindo o gerenciamento de alunos, professores, disciplinas e turmas.

A integração entre Java, MySQL e Power BI possibilita transformar dados acadêmicos em informações relevantes para auxiliar a tomada de decisão.

## 🚀 Tecnologias utilizadas

- Java 26
- Programação Orientada a Objetos
- MySQL
- MySQL Workbench
- JDBC
- Power BI Desktop
- Power Query
- DAX
- IntelliJ IDEA
- Draw.io
- Git e GitHub

## ⚙️ Funcionalidades

- Cadastro e gerenciamento de alunos.
- Cadastro de professores, disciplinas e turmas.
- Relacionamentos acadêmicos.
- Validação de dados e regras de negócio.
- Cálculo de médias acadêmicas.
- Classificação de alunos por desempenho.
- Persistência de dados no MySQL.
- Consultas SQL para análise de informações.
- Dashboards interativos no Power BI.

## 🏗️ Arquitetura do sistema

O sistema foi desenvolvido utilizando uma arquitetura organizada em camadas:

| Camada | Responsabilidade |
|---|---|
| Entity | Representação das entidades do sistema |
| Service | Regras de negócio e validações |
| DAO | Persistência e acesso ao banco de dados |
| Connection | Conexão com o MySQL utilizando JDBC |
| Main | Interação com o usuário pelo console |

## 🗄️ Modelagem de Dados

O banco de dados foi estruturado utilizando os três níveis de modelagem:

- Modelo Conceitual
- Modelo Lógico
- Modelo Físico

### Entidades

- Alunos
- Professores
- Disciplinas
- Turmas
- Turma_Disciplinas

Foram aplicados conceitos de chaves primárias, chaves estrangeiras, relacionamentos, restrições de unicidade e integridade referencial.

## 📊 Business Intelligence

Os dashboards foram desenvolvidos no Power BI, utilizando o MySQL como fonte de dados, com tratamento de informações no Power Query e construção de indicadores de desempenho.

### Dashboard — Gestão Escolar

![Dashboard Gestão Escolar](imagens/Dashboard_Gestao_Escolar.png)

### Dashboard — Desempenho Acadêmico

![Dashboard Desempenho Acadêmico](imagens/Dashboard_Desempenho_Academico.png)

## 📈 Resultados obtidos

| Indicador | Resultado |
|---|---:|
| Total de alunos | 15 |
| Total de professores | 9 |
| Total de disciplinas | 9 |
| Total de turmas | 9 |
| Professores ativos | 7 |
| Professores inativos | 2 |
| Carga horária total | 708 horas |
| Média geral | 6,47 |
| Alunos aprovados | 7 |
| Alunos em recuperação | 5 |
| Alunos reprovados | 3 |
| Taxa de aprovação | 46,67% |


## 📚 Objetivos acadêmicos

- Aplicar conceitos de modelagem de dados.
- Desenvolver um banco de dados relacional.
- Integrar aplicações Java com MySQL.
- Realizar consultas e análises utilizando SQL.
- Aplicar conceitos de ETL e Business Intelligence.
- Desenvolver dashboards para apoiar a tomada de decisão.

## 🔮 Melhorias futuras

- Desenvolvimento de uma API REST com Spring Boot.
- Implementação de autenticação e controle de acesso.
- Criação de uma interface web.
- Vinculação de alunos às turmas e disciplinas.
- Histórico de desempenho acadêmico.
- Implementação de testes automatizados.
