<<<<<<< HEAD
# Employee Management System

A simple web-based Employee Management System built using **Spring Boot** with an **HTML frontend**.

The application provides a basic interface for managing employee information through a Spring Boot backend and a simple HTML-based user interface.

## Features

* Add employee information
* View employee records
* Manage employee details
* Simple and user-friendly web interface

## Tech Stack

* **Java**
* **Spring Boot**
* **HTML**

## Future Improvements

* Add database integration
* Add employee search and filtering
* Add authentication and authorization
* Improve frontend design
=======
## README

# Employee Management System

A Java-based Employee Management System built using Spring Boot and REST APIs. The application provides CRUD operations for managing employee records and follows a simple layered approach using Controller and Service layers.

## Features

* Add a new employee
* View all employees
* Update employee details
* Delete an employee
* In-memory employee data storage using `HashMap`
* RESTful API endpoints
* Separation of request handling and employee management logic using Controller and Service layers

## Tech Stack

* **Language:** Java
* **Framework:** Spring Boot
* **API:** REST API
* **Data Storage:** Java `HashMap`
* **Architecture:** Controller-Service layered approach

## Project Structure

```text
src/main/java/com/Rib/employee/
│
├── Employee.java
├── EmployeeController.java
├── EmployeeService.java
└── EmployeeManagementApplication.java
```

### Components

**Employee.java**

Represents an employee and contains:

* ID
* Name
* Department
* Salary

**EmployeeController.java**

Handles HTTP requests and exposes the REST API endpoints.

**EmployeeService.java**

Contains the employee management logic and manages the in-memory employee collection.

**EmployeeManagementApplication.java**

The main Spring Boot application class responsible for starting the application.

## API Endpoints

| Method | Endpoint                 | Description            |
| ------ | ------------------------ | ---------------------- |
| POST   | `/employees/add`         | Add an employee        |
| GET    | `/employees/all`         | Retrieve all employees |
| PUT    | `/employees/update/{id}` | Update an employee     |
| DELETE | `/employees/delete/{id}` | Delete an employee     |

## Data Storage

The application currently uses:

```java
Map<Integer, Employee>
```

with the employee ID as the key.

This provides simple in-memory storage without requiring an external database.

## Architecture

The application follows a simple layered approach:

```text
Client
   ↓
EmployeeController
   ↓
EmployeeService
   ↓
HashMap
```

The **Controller layer** handles incoming HTTP requests, while the **Service layer** contains the employee management logic. The `HashMap` acts as the in-memory data store.

## Future Improvements

Possible future enhancements include:

* Persistent database storage using MySQL or PostgreSQL
* Spring Data JPA
* Input validation
* Centralized exception handling
* Authentication and authorization
* Employee search and filtering
* Pagination
>>>>>>> fd581a1 (Add service layer to employee management system)
