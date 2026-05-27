# Start Attendance Service on port 8082
Write-Host "Starting Attendance Service on port 8082..." -ForegroundColor Green
Write-Host "==========================================" -ForegroundColor Green

Set-Location "C:\Users\gupta\OneDrive\Desktop\Practical Assessment\attendance-service"
& .\mvnw.cmd spring-boot:run
