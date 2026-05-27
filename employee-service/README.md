# Employee Service Microservice

A standalone Spring Boot microservice for managing employee information.

## Overview

This microservice provides REST APIs to manage employee records. It uses an in-memory database for data storage.

## Features

- **Employee Model**: Fields include id, name, email, department, and baseSalary
- **In-Memory Repository**: No external database dependency
- **REST APIs**: Full CRUD operations for employees
- **Spring Boot**: Latest version with proper dependency management

## Project Structure

```
employee-service/
├── src/
│   └── main/
│       ├── java/com/example/employeeservice/
│       │   ├── model/
│       │   │   └── Employee.java          # Employee entity model
│       │   ├── repository/
│       │   │   └── EmployeeRepository.java # In-memory repository
│       │   ├── controller/
│       │   │   └── EmployeeController.java # REST controller
│       │   └── EmployeeServiceApplication.java
│       └── resources/
│           └── application.properties      # Configuration
├── pom.xml                                  # Maven build configuration
└── README.md                                # This file
```

## Running the Application

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Build and Run

```bash
cd employee-service
mvn clean install
mvn spring-boot:run
```

The application will start on **port 8081** and will be accessible at `http://localhost:8081`

## API Endpoints

### 1. Get Employee by ID
```
GET /employees/{id}
```
**Example:**
```bash
curl http://localhost:8081/employees/1
```

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "department": "Engineering",
  "baseSalary": 75000.0
}
```

### 2. Get All Employees
```
GET /employees
```
**Example:**
```bash
curl http://localhost:8081/employees
```

### 3. Create Employee
```
POST /employees
Content-Type: application/json

{
  "name": "New Employee",
  "email": "new.employee@example.com",
  "department": "Engineering",
  "baseSalary": 80000.0
}
```

### 4. Update Employee
```
PUT /employees/{id}
Content-Type: application/json

{
  "name": "Updated Name",
  "email": "updated.email@example.com",
  "department": "Engineering",
  "baseSalary": 85000.0
}
```

### 5. Delete Employee
```
DELETE /employees/{id}
```

## Sample Data

The application initializes with 5 sample employees:
- John Doe (Engineering, $75,000)
- Jane Smith (Marketing, $65,000)
- Bob Johnson (Sales, $70,000)
- Alice Williams (HR, $60,000)
- Charlie Brown (Finance, $72,000)

## Technologies Used

- **Spring Boot 3.1.5**: Framework for building the microservice
- **Spring Web**: REST API support
- **Lombok**: Reducing boilerplate code
- **Maven**: Build automation and dependency management
- **Java 17**: Programming language

## Error Handling

- **404 Not Found**: When employee ID doesn't exist
- **400 Bad Request**: When invalid request body is provided
- **201 Created**: When employee is successfully created
- **204 No Content**: When employee is successfully deleted

## Future Enhancements

- Connect to a persistent database (PostgreSQL/MySQL)
- Add authentication and authorization
- Implement caching
- Add service discovery
- Implement logging and monitoring
- Add unit and integration tests
