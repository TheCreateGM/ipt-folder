#!/bin/bash
# Run script for Donation Management System

echo "==================================="
echo "Starting Donation Management System"
echo "==================================="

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

# Check if compiled
if [ ! -d "bin" ]; then
    echo "Application not compiled. Running compile script..."
    ./compile.sh
fi

# Run the application
java -cp "bin:$MYSQL_JAR:lib/jcalendar-1.4.jar" DonationManagementApp
