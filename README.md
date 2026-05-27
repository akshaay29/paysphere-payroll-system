# PaySphere Payroll System

PaySphere is a practical microservices payroll application with separate Employee, Attendance, Payslip, and frontend services. The dashboard can search generated payslips and add manually entered payslip details.

## Services

| Service | Port | Description |
| --- | --- | --- |
| Employee Service | `8081` | Stores employee profile and salary details |
| Attendance Service | `8082` | Stores attendance by employee and month |
| Payslip Service | `8083` | Generates payslips from employee and attendance data, and stores manual payslips |
| Frontend | `3000` | PaySphere dashboard UI |

## Requirements

- Java 17 or newer
- Maven Wrapper included in each backend service
- Node.js and npm

## Run Locally

Open four PowerShell terminals from the project folder.

### Employee Service

```powershell
cd employee-service
$env:JAVA_HOME="C:\Program Files\Java\jdk-25"
.\mvnw.cmd spring-boot:run
```

### Attendance Service

```powershell
cd attendance-service
$env:JAVA_HOME="C:\Program Files\Java\jdk-25"
.\mvnw.cmd spring-boot:run
```

### Payslip Service

```powershell
cd payslip-service
$env:JAVA_HOME="C:\Program Files\Java\jdk-25"
.\mvnw.cmd spring-boot:run
```

### Frontend

```powershell
cd payslip-frontend
npm start
```

Open the dashboard:

```text
http://localhost:3000
```

## Sample Data

- Employee ID `1`, Month `May`
- Employee ID `2`, Month `May`
- Employee ID `3`, Month `June`

## API Endpoints

### Employee Service

```text
GET    /employees
GET    /employees/{id}
POST   /employees
PUT    /employees/{id}
DELETE /employees/{id}
```

### Attendance Service

```text
GET    /attendance?employeeId={id}&month={month}
GET    /attendance/all
POST   /attendance
DELETE /attendance?employeeId={id}&month={month}
```

### Payslip Service

```text
GET  /payslip?employeeId={id}&month={month}
POST /payslip
```

Example manual payslip payload:

```json
{
  "employeeId": "6",
  "employeeName": "Riya Sharma",
  "baseSalary": 72000,
  "month": "July",
  "daysAttended": 24,
  "calculatedSalary": null
}
```

When `calculatedSalary` is `null`, the Payslip Service calculates it using:

```text
(baseSalary / 30) * daysAttended
```

## Test

```powershell
cd payslip-service
$env:JAVA_HOME="C:\Program Files\Java\jdk-25"
.\mvnw.cmd '-Dnet.bytebuddy.experimental=true' test
```

The Byte Buddy flag is needed when running the existing Mockito tests with Java 25.
