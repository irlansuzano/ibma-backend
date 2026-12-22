# IBMA - Backend

Este é o backend do sistema IBMA (Igreja Batista Missão Avivada), desenvolvido com Spring Boot.

Para a documentação completa do projeto (Frontend + Backend), consulte o [README principal na raiz do repositório](../README.md).

## Tecnologias
- Java 25
- Spring Boot 3.4.x
- Spring Security + JWT
- Spring Data JPA
- PostgreSQL / H2 Database
- Lombok
- Jakarta Validation

## Execução
1. Certifique-se de ter o JDK 25 instalado.
2. Configure o banco de dados em `src/main/resources/application.properties`.
3. Execute `./mvnw spring-boot:run`.

## Testes
Execute `./mvnw test` para rodar a suíte de testes automatizados.
