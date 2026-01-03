#!/bin/bash

# Note Application - Compilation Script
# This script compiles all Java source files

echo "========================================="
echo "  Compiling Note Application"
echo "========================================="

# Create bin directory if it doesn't exist
mkdir -p bin

# Check if MySQL Connector JAR exists
if [ ! -f "lib/mysql-connector-java-8.0.33.jar" ]; then
    echo "ERROR: MySQL Connector JAR not found!"
    echo "Please download mysql-connector-java-8.0.33.jar"
    echo "and place it in the lib/ directory"
    exit 1
fi

# Compile all Java files
echo "Compiling Java files..."
javac -cp "lib/mysql-connector-java-8.0.33.jar" -d bin src/**/*.java src/*.java

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    echo "To run the application, use:"
    echo "  ./run.sh"
    echo ""
else
    echo "✗ Compilation failed!"
    exit 1
fi
