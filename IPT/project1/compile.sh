#!/bin/bash
# Compilation script for Donation Management System

echo "==================================="
echo "Compiling Donation Management System"
echo "==================================="

# Create bin directory if it doesn't exist
mkdir -p bin

# Find the appropriate MySQL connector
MYSQL_JAR=""
if [ -f "lib/mysql-connector-java-8.0.33.jar" ]; then
    MYSQL_JAR="lib/mysql-connector-java-8.0.33.jar"
elif [ -f "lib/mysql-connector-java-5.1.49.jar" ]; then
    MYSQL_JAR="lib/mysql-connector-java-5.1.49.jar"
elif [ -f "lib/mysql-connector-java-5.1.30.jar" ]; then
    MYSQL_JAR="lib/mysql-connector-java-5.1.30.jar"
elif [ -f "lib/mysql-connector-java-5.1.6.jar" ]; then
    MYSQL_JAR="lib/mysql-connector-java-5.1.6.jar"
else
    echo "Error: MySQL connector JAR not found in lib directory!"
    exit 1
fi

echo "Using MySQL connector: $MYSQL_JAR"

# Download JCalendar if not present
if [ ! -f "lib/jcalendar-1.4.jar" ]; then
    echo "Downloading JCalendar library..."
    wget -O lib/jcalendar-1.4.jar https://repo1.maven.org/maven2/com/toedter/jcalendar/1.4/jcalendar-1.4.jar 2>/dev/null || \
    curl -L -o lib/jcalendar-1.4.jar https://repo1.maven.org/maven2/com/toedter/jcalendar/1.4/jcalendar-1.4.jar
fi

# Compile Java files
echo "Compiling Java source files..."
javac -d bin -cp "$MYSQL_JAR:lib/jcalendar-1.4.jar" src/*.java

if [ $? -eq 0 ]; then
    echo "==================================="
    echo "Compilation successful!"
    echo "==================================="
    echo "To run the application, use: ./run.sh"
else
    echo "==================================="
    echo "Compilation failed!"
    echo "==================================="
    exit 1
fi
