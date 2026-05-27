# Attendance Service Microservice

A standalone Spring Boot microservice for managing employee attendance records.

## Overview

This microservice provides REST APIs to manage employee attendance records. It uses an in-memory database for data storage and supports CORS for frontend integration.

## Features

- **Attendance Model**: Fields include employeeId, month, and daysAttended
- **In-Memory Repository**: No external database dependency with pre-seeded mock data
- **REST APIs**: Full CRUD operations for attendance records
- **CORS Enabled**: Allows requests from frontend on port 3000
- **Spring Boot**: Latest version with proper dependency management

## Project Structure

```
attendance-service/
├── src/
│   └── main/
│       ├── java/com/example/attendanceservice/
│       │   ├── model/
│       │   │   └── Attendance.java          # Attendance entity model
│       │   ├── repository/
│       │   │   └── AttendanceRepository.java # In-memory repository
│       │   ├── controller/
│       │   │   └── AttendanceController.java # REST controller
│       │   ├── config/
│       │   │   └── CorsConfig.java          # CORS configuration
│       │   └── AttendanceServiceApplication.java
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
cd attendance-service
mvn clean install
mvn spring-boot:run
```

The application will start on **port 8082** and will be accessible at `http://localhost:8082`

## API Endpoints

### 1. Get Attendance by employeeId and month (Query Parameters)
```
GET /attendance?employeeId=EMP001&month=May
```
**Example:**
```bash
curl "http://localhost:8082/attendance?employeeId=EMP001&month=May"
```

**Response (200 OK):**
```json
{
  "employeeId": "EMP001",
  "month": "May",
  "daysAttended": 25
}
```

### 2. Get All Attendance Records
```
GET /attendance/all
```
**Example:**
```bash
curl http://localhost:8082/attendance/all
```

### 3. Get Attendance by Employee
```
GET /attendance/employee/{employeeId}
```
**Example:**
```bash
curl http://localhost:8082/attendance/employee/EMP001
```

### 4. Get Attendance by Month
```
GET /attendance/month/{month}
```
**Example:**
```bash
curl http://localhost:8082/attendance/month/May
```

### 5. Create/Update Attendance Record
```
POST /attendance
Content-Type: application/json

{
  "employeeId": "EMP001",
  "month": "July",
  "daysAttended": 20
}
```

### 6. Delete Attendance Record
```
DELETE /attendance?employeeId=EMP001&month=May
```

## Sample Data

The application initializes with the following mock data:

| Employee ID | Month | Days Attended |
|-------------|-------|---------------|
| EMP001      | May   | 25            |
| EMP001      | June  | 22            |
| EMP002      | May   | 20            |
| EMP002      | June  | 23            |
| EMP003      | May   | 18            |
| EMP003      | June  | 24            |
| EMP004      | May   | 22            |
| EMP005      | May   | 21            |

## CORS Configuration

CORS is enabled for the frontend application running on port 3000. The configuration allows:
- **Origins**: `http://localhost:3000`, `http://127.0.0.1:3000`
- **Methods**: GET, POST, PUT, DELETE, OPTIONS
- **Headers**: All headers allowed
- **Credentials**: Enabled
- **Max Age**: 3600 seconds

### Testing CORS with Frontend

From a frontend running on port 3000:

```javascript
fetch('http://localhost:8082/attendance?employeeId=EMP001&month=May')
  .then(response => response.json())
  .then(data => console.log(data))
  .catch(error => console.error('Error:', error));
```

## Technologies Used

- **Spring Boot 3.1.5**: Framework for building the microservice
- **Spring Web**: REST API support and CORS configuration
- **Lombok**: Reducing boilerplate code
- **Maven**: Build automation and dependency management
- **Java 17**: Programming language

## Error Handling

- **404 Not Found**: When attendance record doesn't exist
- **400 Bad Request**: When required query parameters are missing or invalid request body
- **201 Created**: When attendance record is successfully created
- **204 No Content**: When attendance record is successfully deleted

## Future Enhancements

- Connect to a persistent database (PostgreSQL/MySQL)
- Add authentication and authorization
- Implement caching for frequently accessed data
- Add service discovery and load balancing
- Implement logging and monitoring
- Add unit and integration tests
- Generate attendance reports and analytics

## Integration with Employee Service

This Attendance Service can be integrated with the Employee Service (running on port 8081) to create a comprehensive HR management system. The employeeId in attendance records should correspond to employee IDs in the Employee Service.
