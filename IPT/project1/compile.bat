@echo off
REM Compilation script for Donation Management System (Windows)

echo ===================================
echo Compiling Donation Management System
echo ===================================

REM Create bin directory if it doesn't exist
if not exist bin mkdir bin

REM Find the appropriate MySQL connector
set MYSQL_JAR=
if exist "lib\mysql-connector-java-8.0.33.jar" (
    set MYSQL_JAR=lib\mysql-connector-java-8.0.33.jar
) else if exist "lib\mysql-connector-java-5.1.49.jar" (
    set MYSQL_JAR=lib\mysql-connector-java-5.1.49.jar
) else if exist "lib\mysql-connector-java-5.1.30.jar" (
    set MYSQL_JAR=lib\mysql-connector-java-5.1.30.jar
) else if exist "lib\mysql-connector-java-5.1.6.jar" (
    set MYSQL_JAR=lib\mysql-connector-java-5.1.6.jar
) else (
    echo Error: MySQL connector JAR not found in lib directory!
    exit /b 1
)

echo Using MySQL connector: %MYSQL_JAR%

REM Download JCalendar if not present
if not exist "lib\jcalendar-1.4.jar" (
    echo Downloading JCalendar library...
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/com/toedter/jcalendar/1.4/jcalendar-1.4.jar' -OutFile 'lib\jcalendar-1.4.jar'"
)

REM Compile Java files
echo Compiling Java source files...
javac -d bin -cp "%MYSQL_JAR%;lib\jcalendar-1.4.jar" src\*.java

if %errorlevel% equ 0 (
    echo ===================================
    echo Compilation successful!
    echo ===================================
    echo To run the application, use: run.bat
) else (
    echo ===================================
    echo Compilation failed!
    echo ===================================
    exit /b 1
)
