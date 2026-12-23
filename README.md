
## Day 4 - JUnit Test Suites and Mockito

### Objective
To implement comprehensive unit tests for the Student Service Layer using JUnit 5 and Mockito.

### Implementation
- Created StudentService to manage student-related business logic.
- Implemented CRUD operations.
- Added student search by department, age, and name.
- Added exception handling for missing students.
- Added input validation for null students and empty search names.

### Testing Tools
- JUnit 5
- Mockito
- Spring Boot Starter Test

### Test Cases
1. Get all students.
2. Get student by ID.
3. Handle student not found.
4. Save a student.
5. Reject null student input.
6. Update student details.
7. Delete a student.
8. Find students by department.
9. Find students by age.
10. Search students by name.
11. Reject empty search input.

### Design Decisions
- Used the Service Layer to separate business logic from the repository layer.
- Used constructor injection for StudentRepository.
- Used Mockito to mock database responses.
- Used JUnit assertions to verify expected results.
- Used verify() to check repository interactions.
- Unit tests do not require a real database connection.

### Expected Result
All StudentService unit tests should pass successfully.
