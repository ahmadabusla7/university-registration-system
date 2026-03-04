# University Registration System API

A RESTful backend system built with Spring Boot that simulates a university course registration platform.  
The system allows managing students, courses, and enrollments with secure authentication using JWT.

---

## Features

- User authentication with JWT (login / register)
- Manage Students
- Manage Courses
- Course enrollment system
- Prevent duplicate enrollment
- View:
    - courses taken by a student
    - students registered in a course
- Pagination support
- Validation and global error handling
- Swagger API documentation

---

## Technologies Used

- Java 17
- Spring Boot
- Spring Security
- JWT Authentication
- Spring Data JPA / Hibernate
- MySQL
- Maven
- Swagger (OpenAPI)
- Postman

---

## API Endpoints

### Authentication

POST /auth/register  
POST /auth/login

---

### Students

GET /students  
POST /students

---

### Courses

GET /courses  
POST /courses

---

### Enrollment

Register a student in a course

POST /enrollments

View courses taken by a student

GET /enrollments/student/{id}

View students registered in a course

GET /enrollments/course/{id}

Drop a course

DELETE /enrollments/{id}

---

## Example Enrollment Request

POST /enrollments

{
"studentId": 1,
"courseId": 1,
"semester": "2026-Spring"
}

---

## Running the Project

1. Clone the repository

git clone https://github.com/yourusername/university-registration-system.git

2. Configure database in application.properties

Example:

spring.datasource.url=jdbc:mysql://localhost:3306/university
spring.datasource.username=root
spring.datasource.password=yourpassword

3. Run the application

mvn spring-boot:run

---

## API Documentation

Swagger UI:

http://localhost:8080/swagger-ui/index.html

---

## Author

Ahmad Abo Slah  
Computer Science Student