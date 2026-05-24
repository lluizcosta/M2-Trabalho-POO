# M2 – Trabalho Desenvolvimento

Projeto desenvolvido para a disciplina de Algoritmos e Programação I – UNIVALI.

## Integrantes

- Luiz Eduardo Costa
- Deusdith de Souza Neto
- Erik Andriani Vargas

## Descrição

Aplicação CRUD desenvolvida em Java utilizando arquitetura MVC e padrão DAO, com persistência de dados em PostgreSQL.

O sistema permite o gerenciamento de usuários simulando funcionalidades de um sistema estilo WhatsApp.

## Tecnologias utilizadas

- Java
- PostgreSQL
- MVC
- DAO
- Maven
- JDBC

## Estrutura do projeto

```text
src/
├── controller/
├── dao/
├── model/
├── util/
└── view/

script.sql
pom.xml
```

## Como executar

### 1. Banco de dados

Execute o arquivo:

```sql
script.sql
```

no PostgreSQL para criar a estrutura necessária do banco.

### 2. Configurar conexão

Verifique os dados de conexão no arquivo:

```text
src/util/ConexaoBanco.java
```

e altere usuário, senha ou banco caso necessário.

### 3. Executar projeto

Abra o projeto em uma IDE Java (IntelliJ, Eclipse ou NetBeans).

Execute a classe:

```text
Main.java
```

## Observações

O projeto foi desenvolvido seguindo os requisitos solicitados para a atividade M2.