# Employee Management System

A backend application built using Java, Spring Boot, Spring Security, JWT Authentication, and PostgreSQL.

## Features

- Create, view, update, and delete employees
- JWT-based user authentication
- Role-Based Access Control (ADMIN and EMPLOYEE)
- Password encryption
- DTO-based request and response handling
- Input validation
- Global exception handling
- Unit testing using JUnit and Mockito

## Technologies Used

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- PostgreSQL
- JWT
- Maven
- JUnit 5
- Mockito
- Postman

## API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a user |
| POST | `/api/auth/login` | Login and generate JWT |

### Employee Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

## Run Locally

1. Clone the repository.
2. Create a PostgreSQL database named `employee_db`.
3. Configure the environment variables:

   - `DB_PASSWORD`
   - `JWT_SECRET`
   - `ADMIN_PASSWORD`

4. Run the application:

   `.\mvnw.cmd spring-boot:run`

The application runs on port `8081`.

## Testing

Run unit tests using:

`.\mvnw.cmd test`

## Author

Nisha
