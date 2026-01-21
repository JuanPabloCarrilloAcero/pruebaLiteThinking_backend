# Prueba Técnica – Backend (Spring Boot)

REST API with JWT auth + PostgreSQL + PDF inventory generation + email via AWS SES.

## Stack

Java 17 · Spring Boot 3.2.4 · Spring Security (JWT) · Spring Data JPA · PostgreSQL · PDFBox · AWS SES · Gson

## Config (required)

Create `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://<HOST>:5432/<DB>
spring.datasource.username=<USER>
spring.datasource.password=<PASS>
spring.jpa.hibernate.ddl-auto=update
aws.access.key=<AWS_ACCESS_KEY>
aws.secret.key=<AWS_SECRET_KEY>
aws.frontend.url=<FRONTEND_URL>
```

## Run

```bash
mvn spring-boot:run
```

## Tests

```bash
mvn test
```

## Auth

- POST /auth/login → returns JWT string
- Header: Authorization: Bearer <TOKEN>

## Users:

- admin / testAdmin (ADMIN)
- external / testExternal (EXTERNAL)

## Key routes

- /secure/empresas/**
- /secure/productos/**
- /secure/caracteristicas/**
- /secure/ordenes/**
- /secure/emails/send (generates PDF + sends email)

## Docker

```bash
docker build -t prueba-tecnica-backend .
docker run --rm -p 8080:8080 prueba-tecnica-backend
```

