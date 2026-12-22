# IBMA - Sistema de Gestão Eclesiástica

Este é o backend do sistema IBMA, desenvolvido com Spring Boot.

## Tecnologias
- Java 25
- Spring Boot 4.2.0 (Note: Verificado no pom.xml original)
- Spring Data JPA
- H2 Database (Desenvolvimento)
- PostgreSQL (Produção)
- Lombok
- Jakarta Validation

## Configuração de Desenvolvimento
1. Certifique-se de ter o JDK 25 instalado.
2. O banco de dados H2 está configurado para rodar em memória.
3. Console do H2 disponível em: `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:mem:ibmadb`
   - User: `sa`
   - Password: (vazio)

## Endpoints Principais
- `GET /api/events`: Lista todos os eventos.
- `GET /api/events/favorites`: Lista eventos em destaque.
- `POST /api/events`: Cria um novo evento.
- `DELETE /api/events/{id}`: Remove um evento.

## Integração com Frontend
O CORS está configurado para permitir requisições de `http://localhost:5173`.
