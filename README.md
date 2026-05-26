# Banking Test Task

Spring Boot REST API for user contacts, search, JWT authentication, scheduled balance accrual and money transfers.

## Stack

- Java 11
- Spring Boot 2.7
- Maven
- PostgreSQL
- Flyway
- Spring Security + JWT
- Spring Data JPA
- Caffeine cache
- springdoc-openapi Swagger UI
- JUnit 5, MockMvc, Testcontainers

## Run

PostgreSQL is expected on `localhost:5438` with database `banking`, user `postgres`, password `postgres`.

```bash
./mvnw spring-boot:run
```

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

## Build jar

```bash
./mvnw clean package
```

Jar:

```text
target/banking-test-task-1.0.0.jar
```

## Demo credentials

Flyway migration creates demo users. Password for all demo users is:

```text
password123
```

Login:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"login":"ivan@example.com","password":"password123"}'
```

## Main endpoints

- `POST /api/auth/login`
- `GET /api/users`
- `POST /api/me/emails`
- `PUT /api/me/emails/{id}`
- `DELETE /api/me/emails/{id}`
- `POST /api/me/phones`
- `PUT /api/me/phones/{id}`
- `DELETE /api/me/phones/{id}`
- `POST /api/transfers`

## Notes

- Users are created by migrations.
- Each user has exactly one account.
- Balance never becomes negative.
- Transfers lock accounts pessimistically in stable id order to prevent lost updates and deadlocks.
- Balance accrual runs every 30 seconds and caps balance at 207% of the initial deposit.
