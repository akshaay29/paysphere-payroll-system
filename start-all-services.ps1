# Master startup script - runs all services

Write-Host "================================================" -ForegroundColor Cyan
Write-Host "HR Management System - Microservices Startup" -ForegroundColor Cyan
Write-Host "================================================" -ForegroundColor Cyan
Write-Host ""

# Define the services
$services = @(
    @{
        Name = "Employee Service"
        Port = "8081"
        Path = "C:\Users\gupta\OneDrive\Desktop\Practical Assessment\employee-service"
    },
    @{
        Name = "Attendance Service"
        Port = "8082"
        Path = "C:\Users\gupta\OneDrive\Desktop\Practical Assessment\attendance-service"
    },
    @{
        Name = "Payslip Service"
        Port = "8083"
        Path = "C:\Users\gupta\OneDrive\Desktop\Practical Assessment\payslip-service"
    },
    @{
        Name = "Frontend (Node.js)"
        Port = "3000"
        Path = "C:\Users\gupta\OneDrive\Desktop\Practical Assessment\payslip-frontend"
    }
)

# Display instructions
Write-Host "You need to start each service in a separate PowerShell window." -ForegroundColor Yellow
Write-Host "Follow these steps:" -ForegroundColor Yellow
Write-Host ""

$index = 1
foreach ($service in $services) {
    Write-Host "$index. $($service.Name) (Port $($service.Port)):" -ForegroundColor Cyan
    if ($service.Name -eq "Frontend (Node.js)") {
        Write-Host "   cd `"$($service.Path)`"; npm start" -ForegroundColor White
    } else {
        Write-Host "   cd `"$($service.Path)`"; .\mvnw.cmd spring-boot:run" -ForegroundColor White
    }
    Write-Host ""
    $index++
}

Write-Host "================================================" -ForegroundColor Cyan
Write-Host "Once all services are running:" -ForegroundColor Green
Write-Host "- Open http://localhost:3000 in your browser" -ForegroundColor Green
Write-Host "- Try Employee ID: 1, Month: May" -ForegroundColor Green
Write-Host "================================================" -ForegroundColor Cyan
