# Book Catalog API

API RESTful para catálogo de livros desenvolvida com Spring Boot. Este projeto visa fornecer operações CRUD para as entidades `Author` e `Book`, utilizando o padrão de projeto Strategy para a camada de serviço de `Book`.

## Objetivo do Projeto

O objetivo deste projeto é implementar uma API RESTful que permita o gerenciamento de um catálogo de livros, incluindo operações de criação, leitura, atualização e exclusão (CRUD) para as entidades `Author` e `Book`. Além disso, o projeto explora o uso do padrão de projeto Strategy na implementação da camada de serviço de `Book`, promovendo flexibilidade e extensibilidade no código.

## Tecnologias Utilizadas

* **Backend**: Java 21
* **Framework**: Spring Boot
* **Banco de Dados**: PostgreSQL
* **Dependências**:

  * Spring Web
  * Spring Data JPA
  * PostgreSQL Driver
  * Spring Boot DevTools (para LiveReload)

## Estrutura do Projeto

A estrutura do projeto segue uma organização baseada em camadas, com as seguintes pastas principais:

* `src/main/java/com/example/bookcatalog`: Contém o código-fonte da aplicação.

  * `controller`: Contém os controladores REST que expõem os endpoints da API.
  * `service`: Contém as classes de serviço que implementam a lógica de negócios.
  * `model`: Contém as classes de modelo que representam as entidades `Author` e `Book`.
  * `repository`: Contém as interfaces de repositório para acesso ao banco de dados.
  * `dto`: Contém os DTOs referentes aos requests enviados e responses recebidos no controller.
  * `exceptions`: Contém exceptions personalidas, o DTO de erro e a classe de tratamento global de exceptions.

## Endpoints

A API oferece os seguintes endpoints:

### Autores

* `GET /authors`: Lista todos os autores.
* `GET /authors/{id}`: Obtém os livros do autor pelo ID.
* `POST /authors`: Cria um novo autor.
* `PUT /authors/{id}`: Atualiza um autor existente.
* `DELETE /authors/{id}`: Exclui um autor.

### Livros

* `GET /books`: Lista todos os livros.
* `GET /books/{id}`: Obtém um livro pelo ID.
* `POST /books`: Cria um novo livro.
* `PUT /books/{id}`: Atualiza um livro existente.
* `DELETE /books/{id}`: Exclui um livro.

## Como Executar o Projeto

### Pré-requisitos

* Java 21 ou superior
* Maven

### Passos

1. Clone o repositório:

   ```bash
   git clone https://github.com/opmile/book-catalog-api.git
   cd book-catalog-api
   ```

2. Compile e execute o projeto:

   ```bash
   ./mvnw spring-boot:run
   ```

3. A API estará disponível em `http://localhost:8080`.

## Padrão Strategy na Camada de Serviço

A camada de serviço de `Book` utiliza o padrão de projeto Strategy para permitir a implementação de diferentes comportamentos de processamento de livros sem modificar o código existente. Isso é alcançado através da interface `BookValidationStrategy` e suas implementações específicas.

## Preparação para Extensões Futuras

Embora o padrão Strategy tenha sido aplicado na camada de serviço de `Book`, a estrutura do projeto foi preparada para facilitar a implementação de padrões semelhantes na camada de serviço de `Author`. Os DTOs de `Author` implementam uma interface comum, permitindo a introdução de estratégias específicas para o processamento de dados de autores no futuro.
