# Employee Management System

A RESTful Employee Management System developed using **Java, Spring Boot, Spring Data JPA, Hibernate, and PostgreSQL**. The application provides CRUD (Create, Read, Update, Delete) operations for managing employee records through REST APIs.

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
- Persistent employee data storage using PostgreSQL.
- RESTful API architecture.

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

- **Employee:** JPA entity representing employee records.
- **EmployeeController:** Handles incoming HTTP requests.
- **EmployeeService:** Contains business logic.
- **EmployeeRepository:** Uses Spring Data JPA to interact with PostgreSQL.
- **EmployeeManagementApplication:** Main Spring Boot application class.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/employees/add` | Add an employee |
| GET | `/employees/all` | Retrieve all employees |
| PUT | `/employees/update/{id}` | Update an employee |
| DELETE | `/employees/delete/{id}` | Delete an employee |

## Employee Data Model

| Field | Description |
|---|---|
| id | Auto-generated employee ID |
| name | Employee name |
| department | Employee department |
| salary | Employee salary |

## Database Configuration

The application uses PostgreSQL with Spring Data JPA.

Create a database named `employee_db` and configure the connection using environment variables.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/employee_db
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Never commit database credentials to GitHub.

## Running the Application

1. Clone the repository:

```bash
git clone https://github.com/Ribex2005/employee-management-system.git
```

2. Navigate to the project directory:

```bash
cd employee-management-system
```

3. Configure PostgreSQL and the required environment variables.

4. Run the application:

```bash
mvn spring-boot:run
```

The application runs at:

`http://localhost:8080`

## Future Enhancements

- Cloud deployment.
- Input validation and centralized exception handling.
- Authentication and authorization using Spring Security.
- Employee search and filtering.
- Pagination.
- Automated unit and integration testing.