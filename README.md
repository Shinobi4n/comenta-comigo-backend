## Comenta Comigo

API REST em Spring Boot da plataforma Comenta Comigo, uma plataforma para opinar sobre filmes, séries, álbuns, livros e tudo que interessa você e seus amigos!

## Integrantes
- Ruan Araujo dos Santos
- Willyanne Darline Fernandes Lima

## Relacionamentos (cardinalidades)
- **1-1:** Usuário ↔ Perfil
- **1-N:** Obra → Comentários e Avaliações; Usuário → Comentários e Avaliações
- **N-N:** Obra ↔ Gênero (tabela de junção `obra_genero`)

## Documentação da API (Swagger)
Com a aplicação rodando: http://localhost:8080/swagger-ui/index.html

## Tecnologias

- **Java 21** – Linguagem de programação.
- **Spring Boot 4.1.2** – Framework backend.
- **Spring Web MVC** – Desenvolvimento da API REST.
- **Spring Data JPA** – Persistência de dados.
- **Jakarta Bean Validation** – Validação de dados.
- **PostgreSQL** – Banco de dados relacional.
- **Apache Maven** – Gerenciamento de dependências e build.
- **JUnit / Spring Boot Test** – Estrutura de testes automatizados.
- **JaCoCo** – Análise e relatório de cobertura de testes.

## Repositórios

- Front-end: https://github.com/Shinobi4n/comenta-comigo-frontend.git
