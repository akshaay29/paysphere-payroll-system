@echo off
REM Start Employee Service on port 8081

echo.
echo ========================================
echo Starting Employee Service (Port 8081)...
echo ========================================
echo.

cd /d "C:\Users\gupta\OneDrive\Desktop\Practical Assessment\employee-service"

REM Check if mvn command exists
where mvn >nul 2>nul
if errorlevel 1 (
    echo Maven is not installed or not in PATH
    echo Attempting to install Maven...
    echo.
    REM Download Maven using PowerShell
    powershell -Command "Write-Host 'Downloading Maven 3.8.1...'; (New-Object System.Net.WebClient).DownloadFile('https://archive.apache.org/dist/maven/maven-3/3.8.1/binaries/apache-maven-3.8.1-bin.zip', 'apache-maven-3.8.1-bin.zip'); Write-Host 'Extracting Maven...'; Expand-Archive -Path 'apache-maven-3.8.1-bin.zip' -DestinationPath '.'; Write-Host 'Maven installed successfully'"
    cd apache-maven-3.8.1\bin
    mvn spring-boot:run
) else (
    echo Maven found. Starting service...
    mvn spring-boot:run
)

pause
