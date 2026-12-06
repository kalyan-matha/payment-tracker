# Payments API

A REST API for creating and retrieving payments, built with Java 21 and Spring Boot. This is the first service in a learning project that will grow into an event-driven, cloud-deployed system on Microsoft Azure.

## Tech stack

- Java 21 (records for DTOs)
- Spring Boot 4.x: Spring Web, Spring Data JPA, Validation, Actuator
- H2 in-memory database
- JUnit 5, Mockito, AssertJ, MockMvc
- Gradle

## Endpoints

| Method | URL | Description | Response |
|---|---|---|---|
| POST | `/api/payments` | Create a payment | `201 Created` with `Location` header |
| GET | `/api/payments/{id}` | Get a payment by ID | `200 OK` or `404 Not Found` |
| GET | `/api/payments` | List all payments | `200 OK` |

Example request:

```bash
curl -i -X POST localhost:8080/api/payments \
  -H "Content-Type: application/json" \
  -d '{"payerName":"Test User","amount":125.50,"currency":"USD"}'
```

Example response:

```json
{
  "id": "748f4430-df88-4209-b2fe-d803d70ad63f",
  "payerName": "Test User",
  "amount": 125.50,
  "currency": "USD",
  "status": "PENDING",
  "createdAt": "2026-12-06T11:30:00Z"
}
```

## Running locally

Requires Java 21. No other installs needed (the Gradle wrapper is included).

```bash
./gradlew bootRun
```

On Windows, use `gradlew.bat bootRun`.

The API runs at `http://localhost:8080`. Health check: `http://localhost:8080/actuator/health`.

## Running tests

```bash
./gradlew test
```

The test report is generated at `build/reports/tests/test/index.html`.

- **Unit tests** (`PaymentServiceTest`): test the service layer in isolation with a mocked repository.
- **Integration test** (`PaymentsApiIntegrationTest`): starts the full application and exercises the API end to end with MockMvc.

## Design notes

- **Package by feature:** all payment code lives in the `payment` package.
- **DTOs separate from the entity:** request and response records control exactly what the API accepts and returns. Clients cannot set `id`, `status` or `createdAt`.
- **`BigDecimal` for money**, never `double`.
- **Input validation** on request records, with a global exception handler that returns consistent error responses (`400` for invalid input, `404` for unknown payments).
- **Constructor injection** throughout.

## Roadmap

- [x] Week 1: REST API, validation, error handling, tests
- [ ] PostgreSQL, Flyway, Docker, Testcontainers, OpenAPI docs
- [ ] Deploy to Azure (App Service, Azure Database for PostgreSQL, Key Vault)
- [ ] CI/CD with GitHub Actions and Azure Container Apps
- [ ] Event-driven messaging with Azure Service Bus and a Notification service
- [ ] Kubernetes, OAuth2 security, Terraform
