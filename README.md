# AplicandoExpRest

API REST em Java construída para praticar Spring Boot e persistência com Spring Data JPA, com cadastro e consulta de registros de alunos.

## Status

**Projeto de estudo.** Implementa apenas listagem e cadastro de alunos (`GET` e `POST /aluno`); não há atualização ou exclusão nesta versão.

## Stack

- Java 21
- Spring Boot
- API REST (Spring Web)
- Spring Data JPA
- PostgreSQL
- Lombok
- Maven Wrapper

## Funcionalidades implementadas

- Controller REST para registros de alunos.
- Entidade persistente e repositório JPA.
- Configuração de datasource PostgreSQL.

## Como executar

Pré-requisitos: JDK 21 ou superior e PostgreSQL local em execução, com o banco `AppExpRest` criado. O Maven Wrapper está incluso.

Informe as credenciais do banco por variáveis de ambiente (não versione senhas no `application.properties`):

```powershell
$env:SPRING_DATASOURCE_USERNAME = "postgres"
$env:SPRING_DATASOURCE_PASSWORD = "<sua-senha>"
.\mvnw.cmd spring-boot:run
```

A API sobe em `http://localhost:8080`.

## Testes

Há apenas a classe de teste gerada pelo Spring Boot (`contextLoads`); ainda não há suíte de testes própria.

```powershell
.\mvnw.cmd test
```

## Repositório e contato

- Repositório: https://github.com/leofraga93/AplicandoExpRest
- LinkedIn: https://linkedin.com/in/leofraga93
