@echo off
setlocal

set "DIRNAME=%~dp0"
if "%DIRNAME%"=="" set "DIRNAME=."

set "WRAPPER_DIR=%DIRNAME%\.mvn\wrapper"
set "MAVEN_VERSION=3.9.9"
set "MAVEN_ZIP=apache-maven-%MAVEN_VERSION%-bin.zip"
set "MAVEN_HOME=%WRAPPER_DIR%\apache-maven-%MAVEN_VERSION%"
set "MAVEN_CMD=%MAVEN_HOME%\bin\mvn.cmd"

if not exist "%WRAPPER_DIR%" mkdir "%WRAPPER_DIR%"

if not exist "%MAVEN_CMD%" (
    echo Downloading Apache Maven %MAVEN_VERSION%...
    powershell -NoProfile -ExecutionPolicy Bypass -Command "Invoke-WebRequest -UseBasicParsing -Uri 'https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/%MAVEN_VERSION%/%MAVEN_ZIP%' -OutFile '%WRAPPER_DIR%\%MAVEN_ZIP%'"
    if errorlevel 1 goto :fallback

    echo Extracting Apache Maven %MAVEN_VERSION%...
    powershell -NoProfile -ExecutionPolicy Bypass -Command "Expand-Archive -Path '%WRAPPER_DIR%\%MAVEN_ZIP%' -DestinationPath '%WRAPPER_DIR%' -Force"
    if errorlevel 1 goto :fallback
)

if exist "%MAVEN_CMD%" (
    "%MAVEN_CMD%" %*
    exit /b %ERRORLEVEL%
)

:fallback
where mvn >nul 2>nul
if %ERRORLEVEL%==0 (
    mvn %*
    exit /b %ERRORLEVEL%
)

echo ERROR: Maven could not be bootstrapped and no system Maven was found.
echo Install Maven globally or check internet/proxy access and retry.
exit /b 1
