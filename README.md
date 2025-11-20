# ITX Price Service - Technical Test

## Description

REST service developed with Spring Boot to query product prices for an e-commerce chain based on the application date. The service determines the applicable price considering date ranges and priorities.

## Implemented Features

### Main Functionalities

- ✅ **REST API** for price queries with parameters: date, product, and brand
- ✅ **H2 Database** in-memory with preloaded sample data
- ✅ **Priority logic**: automatic selection of the highest priority price when multiple matches exist
- ✅ **Hexagonal Architecture** with clear layer separation (domain, application, infrastructure)
- ✅ **Global exception handling** with standardized responses
- ✅ **Logs/traces** in service layer for debugging and monitoring
- ✅ **Unit and integration tests** with complete coverage
- ✅ **OpenAPI/Swagger documentation** interactive
- ✅ **Postman collection** for manual testing

### Architecture

The project follows a **hexagonal architecture** with Domain-Driven Design (DDD):

```
src/main/java/com/itx/priceservice/
├── domain/                          # Domain layer
│   ├── entity/                      # Business entities
│   │   └── Price.java
│   └── repository/                  # Repository interfaces
│       └── PriceRepository.java
├── application/                     # Application layer
│   ├── dto/                         # Data Transfer Objects
│   │   └── PriceResponse.java
│   └── service/                     # Application services
│       └── PriceService.java
└── infrastructure/                  # Infrastructure layer
    ├── rest/                        # REST controllers
    │   └── PriceController.java
    ├── exception/                   # Exception handling
    │   ├── ErrorResponse.java
    │   ├── GlobalExceptionHandler.java
    │   └── PriceNotFoundException.java
    └── config/                      # Configuration
        └── OpenApiConfig.java
```

### Technology Stack

- **Spring Boot 3.2.5** - Main framework
- **Spring Data JPA** - Data access
- **H2 Database** - In-memory database
- **Lombok** - Boilerplate code reduction
- **JUnit 5** - Testing framework
- **MockMvc** - Integration tests
- **SpringDoc OpenAPI** - API documentation

## Installation and Execution

### 1. Clone or download the project

```bash
cd itx-price-service
```

### 2. Build the project

```bash
mvn clean install
```

### 3. Run the application

```bash
mvn spring-boot:run
```

Or run the generated JAR:

```bash
java -jar target/price-service-1.0.0.jar
```

The application will be available at: `http://localhost:8080`

## API Usage

### Main Endpoint

**GET** `/api/v1/prices`

#### Input parameters:

| Parameter         | Type          | Required    | Description                                      | Example               |
|-------------------|---------------|-------------|--------------------------------------------------|-----------------------|
| `applicationDate` | LocalDateTime | Yes         | Application date (ISO 8601 format)               | 2020-06-14T10:00:00   |
| `productId`       | Long          | Yes         | Product identifier                               | 35455                 |
| `brandId`         | Long          | Yes         | Chain identifier (1 = ZARA)                      | 1                     |

#### Successful response (200 OK):

```json
{
  "productId": 35455,
  "brandId": 1,
  "priceList": 1,
  "startDate": "2020-06-14T00:00:00",
  "endDate": "2020-12-31T23:59:59",
  "price": 35.50,
  "currency": "EUR"
}
```

#### Example request with curl:

```bash
curl -X GET "http://localhost:8080/api/v1/prices?applicationDate=2020-06-14T10:00:00&productId=35455&brandId=1"
```

### Response codes:

- **200 OK** - Price found successfully
- **400 Bad Request** - Invalid or missing parameters
- **404 Not Found** - No applicable price found
- **500 Internal Server Error** - Internal server error

## Interactive Documentation

Once the application is started, access the Swagger documentation:

**Swagger UI**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

**OpenAPI JSON**: [http://localhost:8080/api-docs](http://localhost:8080/api-docs)

## H2 Console

To inspect the in-memory database:

**URL**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

**Credentials:**
- JDBC URL: `jdbc:h2:mem:pricedb`
- Username: `sa`
- Password: *(leave empty)*

## Tests

### Run all tests

```bash
mvn test
```

### Implemented integration tests

The following tests validate the scenarios required in the technical test:

| Test | Date                | Time  | Product  | Brand | Expected Result               |
|------|---------------------|-------|----------|-------|-------------------------------|
| 1    | 2020-06-14          | 10:00 | 35455    | 1     | PriceList=1, Price=35.50 EUR  |
| 2    | 2020-06-14          | 16:00 | 35455    | 1     | PriceList=2, Price=25.45 EUR  |
| 3    | 2020-06-14          | 21:00 | 35455    | 1     | PriceList=1, Price=35.50 EUR  |
| 4    | 2020-06-15          | 10:00 | 35455    | 1     | PriceList=3, Price=30.50 EUR  |
| 5    | 2020-06-16          | 21:00 | 35455    | 1     | PriceList=4, Price=38.95 EUR  |

### Test coverage

- ✅ End-to-end integration tests
- ✅ Service unit tests
- ✅ Error handling tests
- ✅ Parameter validation tests

## Postman Collection

Import the Postman collection located at `postman/ITX-Price-Service.postman_collection.json` to easily test all endpoints.

The collection includes:
- The 5 required tests
- Error cases (404, 400)
- Configured environment variables

## Test Data

The database is automatically initialized with the following data:

| BRAND_ID | START_DATE           | END_DATE             | PRICE_LIST | PRODUCT_ID | PRIORITY | PRICE | CURR |
|----------|----------------------|----------------------|------------|------------|----------|-------|------|
| 1        | 2020-06-14 00:00:00  | 2020-12-31 23:59:59  | 1          | 35455      | 0        | 35.50 | EUR  |
| 1        | 2020-06-14 15:00:00  | 2020-06-14 18:30:00  | 2          | 35455      | 1        | 25.45 | EUR  |
| 1        | 2020-06-15 00:00:00  | 2020-06-15 11:00:00  | 3          | 35455      | 1        | 30.50 | EUR  |
| 1        | 2020-06-15 16:00:00  | 2020-12-31 23:59:59  | 4          | 35455      | 1        | 38.95 | EUR  |

## Project Structure

```
itx-price-service/
├── src/
│   ├── main/
│   │   ├── java/com/itx/priceservice/
│   │   │   ├── domain/              # Entities and repositories
│   │   │   ├── application/         # DTOs and services
│   │   │   ├── infrastructure/      # Controllers and configuration
│   │   │   └── PriceServiceApplication.java
│   │   └── resources/
│   │       ├── application.yml      # Application configuration
│   │       ├── schema.sql           # Database schema
│   │       └── data.sql             # Initial data
│   └── test/
│       └── java/com/itx/priceservice/
│           ├── PriceControllerIntegrationTest.java
│           └── PriceServiceUnitTest.java
├── postman/
│   └── ITX-Price-Service.postman_collection.json
├── pom.xml
└── README.md
```

## Design Decisions

### 1. Hexagonal Architecture
A hexagonal architecture was implemented to:
- Clearly separate responsibilities
- Facilitate testing (decoupling)
- Allow infrastructure changes without affecting business logic

### 2. BigDecimal for prices
`BigDecimal` is used instead of `double` or `float` to:
- Ensure exact precision in monetary calculations
- Avoid rounding errors

### 3. LocalDateTime for dates
`LocalDateTime` is used to represent dates without timezone, simplifying comparisons.

### 4. JPA Query with ORDER BY and LIMIT
The repository query orders by descending priority and limits to 1 result, ensuring efficiency.

### 5. Global exception handling
A `@RestControllerAdvice` centralizes error handling, returning consistent responses.

### 6. Structured logs
Logs are included at key points in the service to facilitate debugging and monitoring.

## Author

Alejandro Jaspe Chamoso
