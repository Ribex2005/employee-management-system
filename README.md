# Employee Management System

A RESTful Employee Management System developed using **Java, Spring Boot, Spring Data JPA, and PostgreSQL**. The application provides CRUD (Create, Read, Update, Delete) operations for managing employee records through REST APIs.

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot
- **Database:** PostgreSQL
- **ORM:** Hibernate / Spring Data JPA
- **Build Tool:** Maven
- **API Testing:** Postman

## Features

- Add new employee records.
- Retrieve all employees.
- Update employee details using employee ID.
- Delete employee records.
- Persist employee data in PostgreSQL.
- Expose RESTful APIs for employee management.

## Project Architecture

The application follows a layered architecture:

```text
Controller
    |
    v
Service
    |
    v
Repository
    |
    v
PostgreSQL Database
```

- **Employee:** Represents the employee entity with ID, name, department, and salary.
- **EmployeeController:** Handles incoming HTTP requests.
- **EmployeeService:** Contains the business logic.
- **EmployeeRepository:** Uses Spring Data JPA to interact with the database.
- **EmployeeManagementApplication:** Main Spring Boot application class.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/employees/add` | Add an employee |
| GET | `/employees/all` | Retrieve all employees |
| PUT | `/employees/update/{id}` | Update an employee |
| DELETE | `/employees/delete/{id}` | Delete an employee |

## Employee Data Model

Each employee record contains:

| Field | Description |
|---|---|
| id | Auto-generated employee ID |
| name | Employee name |
| department | Employee department |
| salary | Employee salary |

## Database Configuration

The application uses PostgreSQL with Spring Data JPA.

Create a database named `employee_db` and configure the database connection in `application.properties`.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/employee_db
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Set the database credentials through environment variables rather than committing passwords to GitHub.

## Running the Application

1. Clone the repository:

```bash
git clone <your-repository-url>
```

2. Navigate to the project directory:

```bash
cd employee-management
```

3. Configure PostgreSQL credentials.

4. Run the application:

```bash
mvn spring-boot:run
```

The application runs at:

```text
http://localhost:8080
```

## Future Enhancements

- Deploy the application to a cloud platform.
- Add input validation and global exception handling.
- Implement authentication and authorization using Spring Security.
- Add automated unit and integration tests.
