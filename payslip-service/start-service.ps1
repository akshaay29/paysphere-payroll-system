# Start Payslip Service on port 8083
Write-Host "Starting Payslip Service on port 8083..." -ForegroundColor Green
Write-Host "=======================================" -ForegroundColor Green

Set-Location "C:\Users\gupta\OneDrive\Desktop\Practical Assessment\payslip-service"
& .\mvnw.cmd spring-boot:run
