
# Day 3 - JPA Hibernate SQL Connect

## Project Description
This project demonstrates how to integrate Spring Boot with JPA, Hibernate, and an H2 database to perform database operations. It includes Student Entity management, repository operations, custom JPQL queries, and input validation.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- JUnit

## Features
- Student Entity Management
- Database Connectivity using H2
- CRUD Operations
- Spring Data JPA Repository
- Custom JPQL Queries
- Student Input Validation
- Automated Testing using JUnit

## Database Details
- Database: H2
- ORM Framework: Hibernate
- Persistence API: JPA

## Input Validation
- @NotBlank – Prevents empty fields.
- @Email – Validates email format.
- @Min – Checks minimum age.
- @Max – Checks maximum age.

## Project Structure
```text
src
 └── main
     ├── java
     │   └── entity
     │   └── repository
     └── resources
         └── application.properties
 └── test
     └── java

pom.xml
README.md
```

## How to Run the Project

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Wait for Maven dependencies to download.
4. Run the Spring Boot application.
5. Check the console for successful startup.

## How to Run Tests
Run the following command:

```bash
mvn test
```

## Learning Outcomes
- Understanding JPA and Hibernate.
- Connecting Spring Boot with an H2 database.
- Performing database operations using repositories.
- Writing custom JPQL queries.
- Implementing input validation.
- Writing automated unit tests.

## Author
Sanjay Ganesh S.

## Internship
Entrepreneurship Network (TEN)

## Day 3 Task
JPA Hibernate SQL Connect
