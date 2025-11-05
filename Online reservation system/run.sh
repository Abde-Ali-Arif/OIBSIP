#!/bin/bash

echo "========================================"
echo " Railway Reservation System - Run"
echo "========================================"
echo

# Check if bin directory exists
if [ ! -d "bin" ]; then
    echo "ERROR: Compiled classes not found!"
    echo "Please run './compile.sh' first."
    exit 1
fi

# Check if SQLite JDBC driver exists
if [ ! -f "lib/sqlite-jdbc-3.43.0.0.jar" ]; then
    echo "ERROR: SQLite JDBC driver not found!"
    echo "Please download sqlite-jdbc-3.43.0.0.jar from:"
    echo "https://github.com/xerial/sqlite-jdbc/releases"
    echo
    echo "Place it in the lib/ folder."
    exit 1
fi

echo "Starting Railway Reservation System..."
echo
echo "Default Login Credentials:"
echo "Username: admin"
echo "Password: admin123"
echo
echo "========================================"
echo

java -cp ".:bin:lib/sqlite-jdbc-3.43.0.0.jar" com.oasis.reservation.Main

echo
echo "Application closed."


