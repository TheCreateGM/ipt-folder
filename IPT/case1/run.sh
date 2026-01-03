#!/bin/bash

# Note Application - Run Script
# This script runs the compiled application

echo "========================================="
echo "  Running Note Application"
echo "========================================="

# Check if bin directory exists
if [ ! -d "bin" ]; then
    echo "ERROR: bin directory not found!"
    echo "Please compile the application first using:"
    echo "  ./compile.sh"
    exit 1
fi

# Check if MySQL Connector JAR exists
if [ ! -f "lib/mysql-connector-java-8.0.33.jar" ]; then
    echo "ERROR: MySQL Connector JAR not found!"
    echo "Please download mysql-connector-java-8.0.33.jar"
    echo "and place it in the lib/ directory"
    exit 1
fi

# Run the application
java -cp "bin:lib/mysql-connector-java-8.0.33.jar" Main
