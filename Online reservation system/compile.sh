#!/bin/bash

echo "========================================"
echo " Railway Reservation System - Compile"
echo "========================================"
echo

# Create bin directory if it doesn't exist
if [ ! -d "bin" ]; then
    mkdir bin
fi

# Create lib directory if it doesn't exist
if [ ! -d "lib" ]; then
    mkdir lib
fi

# Check if SQLite JDBC driver exists
if [ ! -f "lib/sqlite-jdbc-3.43.0.0.jar" ]; then
    echo "ERROR: SQLite JDBC driver not found!"
    echo "Please download sqlite-jdbc-3.43.0.0.jar from:"
    echo "https://github.com/xerial/sqlite-jdbc/releases"
    echo
    echo "Place it in the lib/ folder and run this script again."
    exit 1
fi

echo "Compiling Java source files..."
echo

javac -cp ".:lib/sqlite-jdbc-3.43.0.0.jar" -d bin src/com/oasis/reservation/Main.java src/com/oasis/reservation/database/*.java src/com/oasis/reservation/ui/*.java src/com/oasis/reservation/utils/*.java

if [ $? -eq 0 ]; then
    echo
    echo "========================================"
    echo " Compilation Successful!"
    echo "========================================"
    echo
    echo "Run './run.sh' to start the application."
else
    echo
    echo "========================================"
    echo " Compilation Failed!"
    echo "========================================"
    echo "Please check the error messages above."
fi

echo


