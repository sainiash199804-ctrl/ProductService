# ProductService

ProductService is a Spring Boot REST application for managing products and categories. It demonstrates multiple service and persistence approaches: a database-backed implementation, an external Fake Store API implementation, Redis caching concepts, token validation through a separate user service, JPA repositories, and several JPA inheritance mapping examples.

## Table of contents

- [Features](#features)
- [Technology stack](#technology-stack)
- [Project structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Configuration](#configuration)
- [Running the application](#running-the-application)
- [REST API](#rest-api)
- [Domain model](#domain-model)
- [Service implementations](#service-implementations)
- [JPA inheritance examples](#jpa-inheritance-examples)
- [Tests](#tests)
- [Building and packaging](#building-and-packaging)
- [Troubleshooting](#troubleshooting)

## Features

- REST endpoints for creating, reading, updating, replacing, and deleting products
- MySQL persistence through Spring Data JPA
- Category and product relationships
- Token validation by calling an external user service
- Optional integration with the Fake Store API
- Redis template configuration for product caching
- Global exception handling
- JPA examples for:
  - Single-table inheritance
  - Joined-table inheritance
  - Table-per-class inheritance

## Technology stack

| Area | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 4.2.0 |
| Web | Spring MVC |
| Persistence | Spring Data JPA / Hibernate |
| Database | MySQL |
| Cache integration | Spring Data Redis |
| HTTP client | Spring `RestTemplate` |
| Build tool | Maven |
| Boilerplate reduction | Lombok |
| Testing | JUnit 5, Mockito, Spring Boot Test |

## Project structure

```text
src/
├── main/
│   ├── java/com/example/productservice/
│   │   ├── commons/                 # Token validation integration
│   │   ├── configurations/          # RestTemplate and Redis beans
│   │   ├── controlleradvice/        # Global exception handlers
│   │   ├── controllers/             # REST controllers
│   │   ├── dtos/                    # API and external-service DTOs
│   │   ├── exceptions/              # Product exceptions
│   │   ├── inheritancetypes/        # Joined-table inheritance examples
│   │   ├── joinedtable/             # Joined-table entity examples
│   │   ├── models/                  # Product and Category JPA entities
│   │   ├── projections/             # JPA projection interface
│   │   ├── repositories/            # Spring Data repositories
│   │   ├── services/                # Service interface and implementations
│   │   ├── singletable/             # Single-table entity examples
│   │   └── tableperclass/           # Table-per-class entity examples
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/example/productservice/
        ├── controllers/             # Controller tests
        └── services/                # Service tests
```

The main application entry point is `ProductServiceApplication.java`.

## Prerequisites

- JDK 17 or newer
- Maven 3.8+ or the included Maven wrapper
- A running MySQL server
- A network connection for Maven dependencies and the Fake Store API
- Optionally, Redis and a user service on port `8081`

## Configuration

The application reads MySQL settings from `src/main/resources/application.properties`.

```properties
spring.application.name=ProductService

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.datasource.url=jdbc:mysql://${MYSQL_HOST:localhost}:3306/productservicenov
spring.datasource.username=productserviceuser
spring.datasource.password=
```

Create the configured database and user in MySQL:

```sql
CREATE DATABASE productservicenov;
CREATE USER 'productserviceuser'@'localhost' IDENTIFIED BY 'your-password';
GRANT ALL PRIVILEGES ON productservicenov.* TO 'productserviceuser'@'localhost';
FLUSH PRIVILEGES;
```

Set `MYSQL_HOST` when MySQL is not running on localhost:

**Windows PowerShell**

```powershell
$env:MYSQL_HOST = "localhost"
$env:SPRING_DATASOURCE_PASSWORD = "your-password"
```

**macOS/Linux**

```bash
export MYSQL_HOST=localhost
export SPRING_DATASOURCE_PASSWORD=your-password
```

The repository configuration currently contains an empty datasource password. Supply credentials using the environment variable or update the properties file before running.

The token-validation integration expects a user service endpoint at:

```text
http://localhost:8081/validate-token/{token}
```

Redis support is configured through Spring Data Redis. Add the Redis host and port properties for your environment before starting Redis-backed caching.

## Running the application

From the project root:

**Windows**

```powershell
.\mvnw.cmd spring-boot:run
```

**macOS/Linux**

```bash
./mvnw spring-boot:run
```

The application starts on port `8080` by default.

You can verify the basic controller with:

```text
GET http://localhost:8080/say/hello
GET http://localhost:8080/say/bye
```

## REST API

The product controller is mapped to `/products`.

| Method | Endpoint | Description | Request body | Status |
|---|---|---|---|---|
| `GET` | `/say/hello` | Health/demo greeting | None | Working |
| `GET` | `/say/bye` | Demo goodbye response | None | Working |
| `GET` | `/products/validateToken/{tokenValue}` | Validates a token, then returns all products | None | Working |
| `GET` | `/products/{id}` | Gets a product by ID | None | Working |
| `POST` | `/products` | Creates a product | `Product` JSON | Working |
| `PATCH` | `/products/{id}` | Updates fields of an existing product | `Product` JSON | Working |
| `PUT` | `/products/{id}` | Replaces a product | `Product` JSON | Working |
| `DELETE` | `/products/{id}` | Deletes a product | None | Working |

Example product JSON:

```json
{
  "title": "Wireless Mouse",
  "price": 29.99,
  "category": {
    "name": "Accessories",
    "description": "Computer peripherals"
  }
}
```

Example token request:

```text
GET /products/validateToken/sample-token
```

The response is `401 Unauthorized` when token validation returns no user and `200 OK` with the product list when validation succeeds.

## Domain model

### BaseModel

`BaseModel` is a JPA mapped superclass containing:

- `id`: database-generated primary key
- `createdAt`: creation timestamp
- `updatedAt`: update timestamp

### Product

A `Product` contains:

- `title`
- `price`
- `category`

It belongs to a category through a `@ManyToOne` association. Category persistence is cascaded with `PERSIST`.

### Category

A `Category` contains:

- `name`
- `description`

## Service implementations

`ProductService` defines the operations shared by service implementations.

### SelfProductService

`SelfProductService` is the implementation selected by `ProductController` through `@Qualifier("selfProductService")`. It reads and writes products and categories using MySQL repositories.

It also supports pagination-related operations and sorting by product ID.

### FakeStoreProductService

`FakeStoreProductService` is an alternative implementation named `fakestoreProductService`. It uses:

- Fake Store API for external product operations
- `RestTemplate` for HTTP calls
- `RedisTemplate` for hash-based product caching

The external API base URL is `https://fakestoreapi.com/products`.

## JPA inheritance examples

The project includes entity class groups for learning and testing JPA inheritance strategies:

- `singletable`
- `joinedtable`
- `inheritancetypes.singletable`
- `tableperclass`

These packages demonstrate model variants rather than separate running application modules. Their entity annotations and strategy behavior should be reviewed before combining or activating them in one application context, because JPA class names and inheritance mappings can conflict.

## Tests

The test suite includes Spring context tests, controller tests, and service tests and verifies application behavior.

Run all tests:

```bash
./mvnw test
```

On Windows:

```powershell
.\mvnw.cmd test
```

## Building and packaging

Package the application:

```bash
./mvnw clean package
```

Run the generated JAR:

```bash
java -jar target/ProductService-0.0.1-SNAPSHOT.jar
```

The Maven build:

- Uses Java 17
- Uses the Spring Boot Maven plugin
- Processes Lombok annotations
- Produces `target/ProductService-0.0.1-SNAPSHOT.jar`

## Troubleshooting

### MySQL connection fails

- Confirm MySQL is running.
- Confirm `productservicenov` exists.
- Confirm `MYSQL_HOST`, username, and password are correct.
- Verify that the configured MySQL port is `3306`.

### Token validation fails

- Start the user service on port `8081`.
- Confirm `/validate-token/{token}` is available.
- Confirm the service returns a compatible `UserDto` JSON response.

### Fake Store integration fails

- Confirm outbound network access to `https://fakestoreapi.com`.
- Confirm external API response fields match `FakeStoreProductDto`.

Set `JAVA_HOME` to the JDK installation directory, for example:

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
```
