
# Day 3 - Task 2: Global Error Handlers

## Project Description

This project implements centralized exception handling in a Spring Boot application using @ControllerAdvice. It includes custom exceptions, structured error responses, SLF4J logging, and automated testing to manage application errors effectively.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 Database
- SLF4J
- Logback
- JUnit 5
- Maven

## Features

- Global Exception Handling
- Custom ResourceNotFoundException
- Centralized Error Management
- Structured Error Response
- SLF4J Logging
- HTTP 404 Not Found Handling
- HTTP 400 Bad Request Handling
- HTTP 500 Internal Server Error Handling
- Automated JUnit Tests

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── jpa_hibernate_sql
│   │       ├── controller
│   │       │   └── StudentController.java
│   │       ├── entity
│   │       │   └── Student.java
│   │       ├── repository
│   │       │   └── StudentRepository.java
│   │       ├── exception
│   │       │   ├── ResourceNotFoundException.java
│   │       │   ├── ErrorResponse.java
│   │       │   └── GlobalExceptionHandler.java
│   │       └── JpaHibernateSqlApplication.java
│   │
│   └── resources
│       └── application.properties
│
└── test
    └── java
        └── jpa_hibernate_sql
            └── exception
                └── GlobalExceptionHandlerTest.java

pom.xml
README.md
```

## Exception Handling

The application handles the following exceptions:

| Exception | HTTP Status |
|---|---|
| ResourceNotFoundException | 404 |
| MethodArgumentNotValidException | 400 |
| General Exception | 500 |

## Logging

SLF4J is used to record application errors and unexpected exceptions. Logback is used as the logging implementation.

## API Endpoint

GET /api/students/{id}

Example:

http://localhost:8080/api/students/999

## Sample Error Response

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Student not found with ID: 999"
}
```

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Reload Maven dependencies.
4. Run the Spring Boot application.
5. Test the API using Postman or a browser.

## How to Run Tests

Execute the following command:

```bash
mvn clean test
```

## Learning Outcomes

- Understanding global exception handling.
- Implementing custom exceptions.
- Using @ControllerAdvice and @ExceptionHandler.
- Implementing SLF4J logging.
- Creating structured error responses.
- Writing automated JUnit tests.

## Author

Sanjay Ganesh S.

## Internship

Entrepreneurship Network (TEN)

## Task

Day 3 - Task 2: Global Error Handlers
