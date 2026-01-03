@echo off
REM Download the correct Java 1.6 compatible version of 5.1.31
set CONNECTOR_JAR=mysql-connector-java-5.1.31-bin.jar
set DOWNLOAD_URL=https://repo1.maven.org/maven2/mysql/mysql-connector-java/5.1.31/mysql-connector-java-5.1.31.jar

echo Checking for MySQL Connector...
if not exist "%CONNECTOR_JAR%" (
    echo MySQL Connector not found. Downloading...
    powershell -Command "Invoke-WebRequest -Uri '%DOWNLOAD_URL%' -OutFile '%CONNECTOR_JAR%'"
    if %errorlevel% equ 0 (
        echo Download successful!
    ) else (
        echo Download failed! Please download manually from:
        echo %DOWNLOAD_URL%
        pause
        exit /b 1
    )
) else (
    echo MySQL Connector found.
)

echo.
echo Compiling Triple A Bundle House...
javac -cp ".;%CONNECTOR_JAR%" *.java

if %errorlevel% equ 0 (
    echo.
    echo Compilation successful!
    echo.
    echo Running application...
    echo.
    java -cp ".;%CONNECTOR_JAR%" TripleABundleHouse
) else (
    echo.
    echo Compilation failed!
    pause
)
