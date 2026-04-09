# Product Management REST API

A RESTful API built with Spring Boot for managing products.

## Tech Stack
- Java
- Spring Boot
- Spring Data JPA / Hibernate
- MySQL
- Maven

## Features
- Full CRUD operations
- Pagination and sorting
- Custom exception handling
- Proper HTTP status codes
- Layered architecture (Controller → Service → DAO → Repository)

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /products | Add new product |
| GET | /products | Get all products |
| GET | /products/{id} | Get product by ID |
| PUT | /products/{id} | Update product |
| DELETE | /products/{id} | Delete one product |
| DELETE | /products | Delete all products |
| GET | /products/pages | Get paginated results |

## How to Run
1. Clone the repo
2. Configure MySQL in application.properties
3. Run as Spring Boot application
4. Test endpoints with Postman at localhost:8080
