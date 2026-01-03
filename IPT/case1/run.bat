@echo off
REM Note Application - Run Script for Windows
REM This script runs the compiled application

echo =========================================
echo   Running Note Application
echo =========================================

REM Check if bin directory exists
if not exist bin (
    echo ERROR: bin directory not found!
    echo Please compile the application first using:
    echo   compile.bat
    exit /b 1
)

REM Check if MySQL Connector JAR exists
if not exist "lib\mysql-connector-java-8.0.33.jar" (
    echo ERROR: MySQL Connector JAR not found!
    echo Please download mysql-connector-java-8.0.33.jar
    echo and place it in the lib\ directory
    exit /b 1
)

REM Run the application
java -cp "bin;lib\mysql-connector-java-8.0.33.jar" Main

pause
