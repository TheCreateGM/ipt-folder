@echo off
REM Run script for Donation Management System (Windows)

echo ===================================
echo Starting Donation Management System
echo ===================================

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

REM Check if compiled
if not exist "bin" (
    echo Application not compiled. Running compile script...
    call compile.bat
)

REM Run the application
java -cp "bin;%MYSQL_JAR%;lib\jcalendar-1.4.jar" DonationManagementApp
