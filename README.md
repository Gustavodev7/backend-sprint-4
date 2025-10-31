# Desafio DT – Entrega 4 (Backend escalável)

## O que mudou nesta sprint
- Migrou de H2 (file) para PostgreSQL 16 (via docker-compose).
- Adicionou autenticação com JWT utilizando Spring Security 6.x e Spring Boot 3.5.7. citeturn0search1turn0search2turn0search6
- Endpoints `/api/**` agora exigem token Bearer.
- Criado fluxo `/auth/register` e `/auth/login`.

## Stack
- Java 21 LTS
- Spring Boot 3.5.7 (23 out 2025) citeturn0search1
- Spring Security 6.x (linha atual para Spring Boot 3.5.x) citeturn0search6turn0search15
- PostgreSQL 16 (docker)
- JWT (jjwt 0.12.x)

## Subir banco
```bash
docker compose up -d
```
Isso sobe um Postgres local na porta 5432 com DB `desafiodt`.

Config do datasource (application.properties):
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/desafiodt
spring.datasource.username=desafiodt
spring.datasource.password=desafiodt
spring.jpa.hibernate.ddl-auto=update
```

## Rodar backend
```bash
mvn spring-boot:run
```

## Criar usuário e obter token
Registrar:
```bash
curl -X POST http://localhost:8080/auth/register       -H "Content-Type: application/json"       -d '{"username":"admin","password":"123"}'
```

Login:
```bash
curl -X POST http://localhost:8080/auth/login       -H "Content-Type: application/json"       -d '{"username":"admin","password":"123"}'
```

Resposta esperada:
```json
{ "token": "eyJhbGciOiJIUzI1NiIsInR5cCI..." }
```

## Usar token nos endpoints protegidos
```bash
curl http://localhost:8080/api/readings       -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

`POST /api/readings` também exige o header Authorization agora.

## Equipe / RMs
- Gustavo Sanc – RM 550311
- Lucas Magalhães – RM (preencher)
- Guilherme Bolina – RM (preencher)

## Próximos passos sugeridos
- Roles (ADMIN vs VIEWER)
- Rate limiting / auditoria
- Deploy em nuvem + Postgres gerenciado
