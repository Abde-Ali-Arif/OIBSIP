@echo off
echo ========================================
echo  Railway Reservation System - Compile
echo ========================================
echo.

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir bin

REM Create lib directory if it doesn't exist
if not exist "lib" mkdir lib

REM Check if SQLite JDBC driver exists
if not exist "lib\sqlite-jdbc-3.43.0.0.jar" (
    echo ERROR: SQLite JDBC driver not found!
    echo Please download sqlite-jdbc-3.43.0.0.jar from:
    echo https://github.com/xerial/sqlite-jdbc/releases
    echo.
    echo Place it in the lib\ folder and run this script again.
    pause
    exit /b 1
)

echo Compiling Java source files...
echo.

javac -cp ".;lib\sqlite-jdbc-3.43.0.0.jar" -d bin src\com\oasis\reservation\Main.java src\com\oasis\reservation\database\*.java src\com\oasis\reservation\ui\*.java src\com\oasis\reservation\utils\*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo  Compilation Successful!
    echo ========================================
    echo.
    echo Run 'run.bat' to start the application.
) else (
    echo.
    echo ========================================
    echo  Compilation Failed!
    echo ========================================
    echo Please check the error messages above.
)

echo.
pause


