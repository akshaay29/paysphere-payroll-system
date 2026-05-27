# Start Employee Service on port 8081
Write-Host "Starting Employee Service on port 8081..." -ForegroundColor Green
Write-Host "======================================" -ForegroundColor Green

Set-Location "C:\Users\gupta\OneDrive\Desktop\Practical Assessment\employee-service"
& .\mvnw.cmd spring-boot:run
