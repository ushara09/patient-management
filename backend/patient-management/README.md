# Patient Manager API

REST API for managing patient records.

## Stack
Java 17, Spring Boot 3.2, PostgreSQL, Maven, Swagger

## Prerequisites
- Java 17+, Maven 3.8+, PostgreSQL 14+

## Setup

1. Create database: `CREATE DATABASE patient_db;`
2. Update credentials in `application.properties`
3. Run: `./mvnw spring-boot:run`
4. Build JAR: `./mvnw clean package`

## API Docs
`http://localhost:8080/swagger-ui.html`

## Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/patients | Get all patients |
| GET | /api/patients/{id} | Get by ID |
| POST | /api/patients | Create patient |
| PUT | /api/patients/{id} | Update patient |
| DELETE | /api/patients/{id} | Delete patient |

## Tests
`./mvnw test`