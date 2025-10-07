# User Management Backend

## Overview
This Spring Boot application orchestrates loading user data from an external dataset (https://dummyjson.com/users) into an in-memory H2 database and exposes RESTful endpoints for user search and retrieval.

## Features
- Load users from external API to H2 DB
- Free text search on firstName, lastName, and ssn
- Find user by id or email
- Input validation and global exception handling
- Application logging
- Environment layering and externalized config
- Swagger/OpenAPI documentation

## Endpoints
- `POST /api/users/load` - Load all users from external API
- `GET /api/users?search=...` - Search users by firstName, lastName, or ssn
- `GET /api/users/{id}` - Get user by id
- `GET /api/users/by-email?email=...` - Get user by email

## Setup
1. Java 17 and Maven required
2. Clone the repo
3. Run `mvnw spring-boot:run` or use your IDE
4. Access H2 console at `/h2-console` (JDBC URL: `jdbc:h2:mem:userdb`)
5. Swagger UI at `/swagger-ui.html`

## Testing
Run `mvnw test` to execute unit and integration tests.

## Configuration
See `src/main/resources/application.properties` for DB and API config.

## Code Quality
- SOLID principles
- Modular structure
- Unit and integration tests
- Logging and error handling
"# orchestration-api-search-back-end" 
