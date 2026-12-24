# Expense Tracker REST API

REST API for tracking users, categories, expenses and monthly budgets.

## Tech stack
Java, Spring Boot, Spring Data JPA, MySQL, MapStruct, Lombok,
Bean Validation, JUnit 5, Mockito, MockMvc, Maven

## Features
- Layered design: controller, service, repository
- DTOs with MapStruct (responses include user and category names)
- Request validation with `@Valid`
- Global exception handling (400, 404, 409 responses)
- Duplicate checks with database unique constraints
- Passwords hashed with BCrypt
- Unit tests (service layer) and controller tests (MockMvc)

## Run locally
1. Create a MySQL database: `CREATE DATABASE expense_tracker;`
2. Set environment variables: `DB_PASSWORD` (and optionally `DB_USERNAME`, default `root`)
3. Run `ExpenseTrackerApiApplication`, or `mvn spring-boot:run`
4. The API runs at `http://localhost:8080`

Base URL: `http://localhost:8080`

| Resource | Base path | Operations |
|---|---|---|
| Users | `/api/user` | create, get all, update, delete |
| Categories | `/api/category` | create, get one, get all, update, delete |
| Expenses | `/api/expense` | create, get one, get all, update, delete |
| Budgets | `/api/budget` | create, get one, get all, update, delete |

## Endpoints (budget)
| Method | URL | Description |
|---|---|---|
| POST | /api/budget | Create a budget |
| GET | /api/budget/{id} | Get one budget |
| GET | /api/budget | Get all budgets |
| PUT | /api/budget/{id} | Update the monthly limit |
| DELETE | /api/budget/{id} | Delete a budget |

## Endpoints (expense)
| Method | URL | Description |
|---|---|---|
| POST | /api/expense | Create a expense |
| GET | /api/expense/{id} | Get one expense |
| GET | /api/expense| Get all expenses |
| PUT | /api/expense/{id}| Update the amount or description |
| DELETE | /api/expense/{id} | Delete a expense |

## Endpoints (category)
| Method | URL | Description |
|---|---|---|
| POST | /api/category | Create a category |
| GET | /api/category/{id} | Get one category |
| GET | /api/category| Get all categories |
| PUT | /api/category/{id} | Update the category name |
| DELETE | /api/category/{id} | Delete a category |

## Endpoints (user)
| Method | URL | Description |
|---|---|---|
| POST | /api/user | Create a user |
| GET | /api/user/{id} | Get one user |
| GET | /api/user| Get all users |
| PUT | /api/user/{id} | Update the name or email |
| DELETE | /api/user/{id} | Delete a user |

Sample requests:

`POST /api/user`
```json
{ "name": "Alice", "email": "alice@mail.com", "password": "pass1234" }
```

`POST /api/expense`
```json
{ "userId": 1, "categoryId": 1, "amount": 600, "description": "Lunch" }
```

`POST /api/budget`
```json
{ "userId": 1, "categoryId": 1, "monthlyLimit": 4500 }
```

## Error format
```json
{
  "timeStamp": "2026-12-23T18:41:05",
  "statusCode": 400,
  "error": "Bad Request",
  "message": "Validation Failed",
  "path": "/api/expense",
  "fieldErrors": { "categoryId": "Category id is required" }
}
```

| Status | When |
|---|---|
| 400 | Validation failed (missing or invalid field) |
| 404 | Resource not found |
| 409 | Duplicate (email, category name, budget) |

## API Documentation

Swagger UI: http://localhost:8080/swagger-ui/index.html



![Swagger UI](ExpenseTrackerAPI/screenshots/swagger.png)

## Run tests
`mvn test`
