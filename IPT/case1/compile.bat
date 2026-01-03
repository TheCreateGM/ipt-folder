@echo off
REM Note Application - Compilation Script for Windows
REM This script compiles all Java source files

echo =========================================
echo   Compiling Note Application
echo =========================================

REM Create bin directory if it doesn't exist
if not exist bin mkdir bin

REM Check if MySQL Connector JAR exists
if not exist "lib\mysql-connector-java-8.0.33.jar" (
    echo ERROR: MySQL Connector JAR not found!
    echo Please download mysql-connector-java-8.0.33.jar
    echo and place it in the lib\ directory
    exit /b 1
)

REM Compile all Java files
echo Compiling Java files...
javac -cp "lib\mysql-connector-java-8.0.33.jar" -d bin src\database\*.java src\models\*.java src\dao\*.java src\gui\*.java src\Main.java

REM Check if compilation was successful
if %errorlevel% equ 0 (
    echo Compilation successful!
    echo.
    echo To run the application, use:
    echo   run.bat
    echo.
) else (
    echo Compilation failed!
    exit /b 1
)

pause
