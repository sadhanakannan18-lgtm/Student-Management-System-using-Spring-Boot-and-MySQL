# Student Management System

A Java Full-Stack backend application built using **Java, Spring Boot, Spring Data JPA, and MySQL**. This project provides REST APIs to manage student records with CRUD operations, DTO architecture, input validation, and centralized exception handling.

## Features

- Create new student records
- Retrieve all students
- Retrieve a student by ID
- Update existing student details
- Delete student records
- DTO-based request and response handling
- Input validation using Jakarta Bean Validation
- Centralized exception handling
- MySQL database integration

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 4.2.0 | Backend framework |
| Spring Data JPA | Database operations |
| MySQL | Relational database |
| Maven | Build and dependency management |
| Jakarta Validation | Request validation |
| Postman | API testing |
| Git & GitHub | Version control |

## Project Structure

```text
studentmanagement/
│
├── src/
│   └── main/
│       ├── java/com/example/studentmanagement/
│       │   ├── controller/
│       │   │   └── StudentController.java
│       │   ├── service/
│       │   │   └── StudentService.java
│       │   ├── repository/
│       │   │   └── StudentRepository.java
│       │   ├── entity/
│       │   │   └── Student.java
│       │   ├── dto/
│       │   │   ├── StudentRequestDTO.java
│       │   │   └── StudentResponseDTO.java
│       │   ├── exception/
│       │   │   ├── StudentNotFoundException.java
│       │   │   └── GlobalExceptionHandler.java
│       │   └── StudentmanagementApplication.java
│       │
│       └── resources/
│           └── application.properties
│
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE student_db;
```

Configure your database connection in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the username and password with your local MySQL credentials. Do not commit real credentials to GitHub.

## How to Run

### 1. Clone the repository

```bash
git clone https://github.com/sadhanakannan18-lgtm/Student-Management-System-using-Spring-Boot-and-MySQL.git
```

### 2. Open the project folder

```bash
cd studentmanagement
```

### 3. Run the application

For Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs at:

```text
http://localhost:8080
```

## REST API Endpoints

Base URL: `http://localhost:8080/students`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Create a student |
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get student by ID |
| PUT | `/students/{id}` | Update student |
| DELETE | `/students/{id}` | Delete student |

## Sample API Request

### Create Student

**POST** `/students`

Request Body:

```json
{
  "name": "Hana",
  "email": "hana@gmail.com",
  "age": 20
}
```

Sample Response:

```json
{
  "id": 1,
  "name": "Hana",
  "email": "hana@gmail.com",
  "age": 20
}
```

## DTO Architecture

This project uses Data Transfer Objects (DTOs) to separate API request and response data from the database entity.

- `StudentRequestDTO`: Receives student information from API requests.
- `StudentResponseDTO`: Returns student information to API clients.
- `Student`: Represents the database entity.

## Validation and Exception Handling

- Student name cannot be empty.
- Email must be valid.
- Age must be between 1 and 100.
- Student not found errors return HTTP 404.
- Invalid request data returns HTTP 400.
- Global exception handling provides consistent error responses.

## Testing

All REST API endpoints were tested using **Postman**.

Tested operations:
- Create student
- Retrieve all students
- Retrieve student by ID
- Update student
- Delete student
- Invalid input validation
- Student not found exception handling

## Future Improvements

- Pagination and sorting
- Search students by name
- Swagger / OpenAPI documentation
- Spring Security and authentication
- Frontend integration using React

## Author

**Sadhana K**

Computer Science Engineering Student

Project: Student Management System

Built as a hands-on project to learn Java backend development and REST API design.
