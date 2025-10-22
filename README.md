# Academia API

Projeto starter: API RESTful usando Spring Boot + Spring Data JPA (Java 17) para gerenciar uma academia.

Inclui:
- PostgreSQL (docker-compose)
- Flyway (script inicial)
- Repositório customizado (AlunoRepositoryCustom)
- OpenAPI (Swagger UI)

## Como rodar

1. Subir o banco:
   ```
   docker compose up -d
   ```
2. Configurar variáveis (opcional)
   ```
   export DATABASE_URL=jdbc:postgresql://localhost:5432/academia
   export DATABASE_USER=postgres
   export DATABASE_PASSWORD=postgres
   ```
3. Rodar com Maven:
   ```
   mvn spring-boot:run
   ```
4. Acessar API:
   - Swagger UI: http://localhost:8080/swagger-ui.html  (ou /swagger-ui/index.html)
   - Endpoints: /api/alunos

## Estrutura
Projeto com entidades, repositórios, serviço e controller para Aluno, Plano, Instrutor e Aula.
