# Fintech Backend

API REST desenvolvida em Spring Boot para um projeto acadêmico de controle financeiro.

## Tecnologias Utilizadas

* Java
* Spring Boot
* Maven
* Oracle Database

## Funcionalidades

* Cadastro de usuários
* Gerenciamento de contas
* Controle de movimentações financeiras
* Consulta de dados financeiros

## Arquitetura

O projeto segue uma arquitetura em camadas:

- Controller: recebe e processa requisições HTTP.
- Service: contém as regras de negócio.
- Repository: realiza o acesso aos dados.
- Model: representa as entidades do sistema.

## Banco de Dados

O sistema utiliza Oracle Database para persistência dos dados, integrado através do Spring Data JPA.

## Endpoints Principais

| Recurso | Base URL |
|----------|----------|
| Usuários | /api/usuarios |
| Contas | /api/contas |
| Categorias | /api/categorias |
| Entradas | /api/entradas |
| Saídas | /api/saidas |
| Investimentos | /api/investimentos |

## Como executar

1. Clone o repositório
2. Configure o banco de dados no arquivo `application.properties`
3. Execute a aplicação pelo IntelliJ IDEA ou Maven

## Autor

Luiz Oliveira

## Observações

Projeto desenvolvido para fins acadêmicos na FIAP.
