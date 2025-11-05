@echo off
echo ========================================
echo  Railway Reservation System - Run
echo ========================================
echo.

REM Check if bin directory exists
if not exist "bin" (
    echo ERROR: Compiled classes not found!
    echo Please run 'compile.bat' first.
    pause
    exit /b 1
)

REM Check if SQLite JDBC driver exists
if not exist "lib\sqlite-jdbc-3.43.0.0.jar" (
    echo ERROR: SQLite JDBC driver not found!
    echo Please download sqlite-jdbc-3.43.0.0.jar from:
    echo https://github.com/xerial/sqlite-jdbc/releases
    echo.
    echo Place it in the lib\ folder.
    pause
    exit /b 1
)

echo Starting Railway Reservation System...
echo.
echo Default Login Credentials:
echo Username: admin
echo Password: admin123
echo.
echo ========================================
echo.

java -cp ".;bin;lib\sqlite-jdbc-3.43.0.0.jar" com.oasis.reservation.Main

echo.
echo Application closed.
pause


