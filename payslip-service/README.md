# Payslip Service Microservice

A Spring Boot orchestrator microservice that generates payslips by fetching data from Employee and Attendance services.

## Overview

This microservice acts as an orchestrator, combining employee information from the Employee Service (port 8081) and attendance data from the Attendance Service (port 8082) to generate complete payslips with calculated salaries.

## Features

- **HTTP Client Integration**: Fetches data from Employee Service and Attendance Service
- **Orchestration Pattern**: Combines data from multiple microservices
- **Salary Calculation**: Calculates monthly salary based on base salary and days attended
- **Error Handling**: Returns 404 when employee or attendance records are missing
- **CORS Enabled**: Allows requests from frontend on port 3000
- **Spring Boot**: Latest version with proper dependency management

## Project Structure

```
payslip-service/
├── src/
│   └── main/
│       ├── java/com/example/payslipservice/
│       │   ├── model/
│       │   │   ├── Payslip.java             # Payslip domain model
│       │   │   ├── EmployeeDTO.java         # Employee data transfer object
│       │   │   └── AttendanceDTO.java       # Attendance data transfer object
│       │   ├── client/
│       │   │   ├── EmployeeServiceClient.java    # HTTP client for Employee Service
│       │   │   └── AttendanceServiceClient.java  # HTTP client for Attendance Service
│       │   ├── service/
│       │   │   └── PayslipService.java      # Business logic for payslip generation
│       │   ├── controller/
│       │   │   └── PayslipController.java   # REST controller
│       │   ├── config/
│       │   │   ├── RestTemplateConfig.java  # REST template configuration
│       │   │   └── CorsConfig.java          # CORS configuration
│       │   └── PayslipServiceApplication.java
│       └── resources/
│           └── application.properties      # Configuration
├── pom.xml                                  # Maven build configuration
└── README.md                                # This file
```

## Running the Application

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- Employee Service running on port 8081
- Attendance Service running on port 8082

### Build and Run

```bash
cd payslip-service
mvn clean install
mvn spring-boot:run
```

The application will start on **port 8083** and will be accessible at `http://localhost:8083`

## API Endpoints

### 1. Generate Payslip (Orchestration Endpoint)
```
GET /payslip?employeeId={id}&month={month}
```

**Required Query Parameters:**
- `employeeId`: Employee ID (must match employee in Employee Service)
- `month`: Month name (must match attendance record in Attendance Service)

**Example:**
```bash
curl "http://localhost:8083/payslip?employeeId=1&month=May"
```

**Response (200 OK):**
```json
{
  "employeeId": "1",
  "employeeName": "John Doe",
  "baseSalary": 75000.0,
  "month": "May",
  "daysAttended": 25,
  "calculatedSalary": 62500.0
}
```

**Response (404 Not Found):**
Returned if:
- Employee with given ID does not exist in Employee Service
- Attendance record for employee and month does not exist in Attendance Service

```json
null
```

## Salary Calculation

The payslip service calculates monthly salary using the formula:

$$\text{calculatedSalary} = \left(\frac{\text{baseSalary}}{30}\right) \times \text{daysAttended}$$

**Example:**
- Base Salary: $75,000
- Days Attended: 25
- Daily Rate: 75,000 / 30 = $2,500
- Calculated Salary: 2,500 × 25 = **$62,500.00**

The result is rounded to 2 decimal places.

## Orchestration Flow

```
Client Request
    ↓
Payslip Controller (/payslip)
    ↓
Payslip Service (generatePayslip)
    ├─→ EmployeeServiceClient (fetch from port 8081)
    │   └─→ Employee Service: GET /employees/{id}
    │
    └─→ AttendanceServiceClient (fetch from port 8082)
        └─→ Attendance Service: GET /attendance?employeeId={id}&month={month}
    ↓
Calculate Salary
    ↓
Return Payslip to Client
```

## CORS Configuration

CORS is enabled for frontend applications running on port 3000. The configuration allows:
- **Origins**: `http://localhost:3000`, `http://127.0.0.1:3000`
- **Methods**: GET, POST, PUT, DELETE, OPTIONS
- **Headers**: All headers allowed
- **Credentials**: Enabled
- **Max Age**: 3600 seconds

### Testing CORS with Frontend

From your frontend on port 3000:

```javascript
fetch('http://localhost:8083/payslip?employeeId=1&month=May')
  .then(response => response.json())
  .then(data => console.log(data))
  .catch(error => console.error('Error:', error));
```

## Error Handling

The service implements comprehensive error handling:

### 404 Not Found
Returned when:
- Employee with given ID doesn't exist in Employee Service
- Attendance record for employee and month doesn't exist in Attendance Service
- Both services are unavailable

### 400 Bad Request
Returned when:
- Query parameters are missing (employeeId or month)
- employeeId is not a valid number

### 500 Internal Server Error
Returned for unexpected errors during payslip generation

## Logging

The service includes comprehensive logging at DEBUG level:
- Employee Service client calls
- Attendance Service client calls
- Payslip generation process
- Error scenarios

View logs in the console output when running with Spring Boot.

## Technologies Used

- **Spring Boot 3.1.5**: Framework for building the microservice
- **Spring Web**: REST API support and CORS configuration
- **RestTemplate**: HTTP client for inter-service communication
- **Lombok**: Reducing boilerplate code
- **Jackson**: JSON processing for DTOs
- **Maven**: Build automation and dependency management
- **Java 17**: Programming language

## Integration with Other Services

This service integrates with:
1. **Employee Service** (port 8081) - Fetches employee details
2. **Attendance Service** (port 8082) - Fetches attendance records

Ensure both services are running before starting the Payslip Service.

## Future Enhancements

- Implement caching to reduce repeated service calls
- Add retry logic with exponential backoff for resilience
- Implement circuit breaker pattern
- Add service discovery (e.g., Eureka)
- Cache payslip generation results
- Add batch payslip generation for multiple employees
- Implement payslip archiving and retrieval
- Add payslip PDF generation
- Implement deductions and additional earnings
- Add tax calculations
