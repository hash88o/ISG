@echo off
echo ========================================
echo    Program Chair Backend Startup
echo ========================================
echo.

echo Checking prerequisites...

REM Check Java
echo Checking Java installation...
java -version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Java is not installed or not in PATH
    echo Please install Java 17+ and add it to your PATH
    echo.
    pause
    exit /b 1
)
echo [OK] Java is installed

REM Check Maven
echo Checking Maven installation...
mvn --version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Maven is not installed or not in PATH
    echo Please install Apache Maven and add it to your PATH
    echo.
    pause
    exit /b 1
)
echo [OK] Maven is installed

REM Check directory
echo Checking project structure...
if not exist "program-chair-backend" (
    echo [ERROR] program-chair-backend directory not found
    echo Please run this script from the ISG project root directory
    echo Current directory: %CD%
    echo.
    pause
    exit /b 1
)
echo [OK] Project structure found

echo.
echo ========================================
echo    Starting Backend Build Process
echo ========================================
echo.

cd program-chair-backend

echo Building application with Maven...
mvn clean install -q
if errorlevel 1 (
    echo [ERROR] Maven build failed
    echo Check the error messages above
    echo.
    pause
    exit /b 1
)

echo.
echo ========================================
echo    Starting Spring Boot Application
echo ========================================
echo.
echo Backend will be available at: http://localhost:8080
echo H2 Database Console at: http://localhost:8080/h2-console
echo.
echo Database Connection Details:
echo   URL: jdbc:h2:mem:testdb
echo   Username: sa
echo   Password: (leave empty)
echo.
echo Press Ctrl+C to stop the server
echo.

mvn spring-boot:run