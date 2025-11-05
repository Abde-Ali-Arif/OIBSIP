# Setup Guide - Railway Reservation System

This guide will help you set up and run the Railway Reservation System on your machine.

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

1. **Java Development Kit (JDK) 8 or higher**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Or use OpenJDK: https://openjdk.org/

2. **SQLite JDBC Driver**
   - Download from: https://github.com/xerial/sqlite-jdbc/releases
   - Required version: 3.43.0.0 or higher

## 🔧 Installation Steps

### Step 1: Verify Java Installation

Open a terminal/command prompt and run:

```bash
java -version
javac -version
```

You should see the Java version information. If not, install JDK and set up JAVA_HOME environment variable.

### Step 2: Download SQLite JDBC Driver

1. Go to: https://github.com/xerial/sqlite-jdbc/releases
2. Download `sqlite-jdbc-3.43.0.0.jar`
3. Create a `lib` folder in the project root directory
4. Place the downloaded JAR file in the `lib` folder

Your project structure should look like:
```
OIBSIP/
├── lib/
│   └── sqlite-jdbc-3.43.0.0.jar
├── src/
│   └── com/...
├── compile.bat (or compile.sh)
└── run.bat (or run.sh)
```

### Step 3: Compile the Project

#### On Windows:
```batch
compile.bat
```

#### On Linux/Mac:
```bash
chmod +x compile.sh
./compile.sh
```

### Step 4: Run the Application

#### On Windows:
```batch
run.bat
```

#### On Linux/Mac:
```bash
chmod +x run.sh
./run.sh
```

## 🎯 Using an IDE

### Eclipse

1. Create a new Java Project
2. Copy the `src` folder into your project
3. Right-click on the project → Build Path → Configure Build Path
4. Click "Add External JARs"
5. Select `sqlite-jdbc-3.43.0.0.jar` from the `lib` folder
6. Click Apply and Close
7. Run `Main.java` as Java Application

### IntelliJ IDEA

1. Open or Import the project
2. Go to File → Project Structure → Libraries
3. Click + (Add) → Java
4. Select `sqlite-jdbc-3.43.0.0.jar` from the `lib` folder
5. Click Apply and OK
6. Right-click on `Main.java` → Run 'Main.main()'

### NetBeans

1. Create a new Java Application project
2. Copy the `src` folder into your project
3. Right-click on Libraries → Add JAR/Folder
4. Select `sqlite-jdbc-3.43.0.0.jar` from the `lib` folder
5. Right-click on `Main.java` → Run File

### Visual Studio Code

1. Install Java Extension Pack
2. Open the project folder
3. Create `.vscode/settings.json`:
```json
{
    "java.project.referencedLibraries": [
        "lib/**/*.jar"
    ]
}
```
4. Press F5 to run

## 🔍 Troubleshooting

### Issue: "ClassNotFoundException: org.sqlite.JDBC"

**Solution:** The SQLite JDBC driver is not in the classpath
- Verify the JAR file is in the `lib` folder
- Ensure you're using the correct classpath in the compile/run commands

### Issue: "javac is not recognized as an internal or external command"

**Solution:** Java is not properly installed or not in PATH
- Install JDK
- Set JAVA_HOME environment variable
- Add Java bin directory to PATH

### Issue: Database Error on First Run

**Solution:** Permission issue or locked database
- Check if the application directory has write permissions
- Close any other instances of the application
- Delete `reservation_system.db` and restart

### Issue: GUI Not Displaying Properly

**Solution:** Java Swing rendering issue
- Update your JDK to the latest version
- Try setting the system look and feel (already done in code)

## 📊 Database Information

The application automatically creates a SQLite database file named `reservation_system.db` in the project root directory on first run.

### Default Data

- **Admin User:**
  - Username: admin
  - Password: admin123

- **Sample Trains:** 5 pre-loaded trains for testing

### Resetting Database

To reset the database:
1. Close the application
2. Delete `reservation_system.db` file
3. Restart the application (new database will be created)

## 🧪 Testing the Application

### Test Scenario 1: User Registration and Login

1. Run the application
2. Click "REGISTER"
3. Fill in the registration form
4. Login with the new credentials

### Test Scenario 2: Making a Reservation

1. Login to the system
2. Click "NEW RESERVATION"
3. Fill in passenger details:
   - Name: John Doe
   - Age: 30
   - Gender: Male
   - Mobile: 9876543210
   - Email: john@example.com
4. Enter Train Number: 12345
5. Click "Search" (Rajdhani Express should appear)
6. Select class and date
7. Choose From and To locations
8. Click "INSERT"
9. Note the PNR number generated

### Test Scenario 3: Cancelling a Ticket

1. From dashboard, click "CANCEL TICKET"
2. Enter the PNR number from Test Scenario 2
3. Click "SEARCH"
4. Verify all details are displayed
5. Click "CANCEL TICKET"
6. Confirm cancellation

### Test Scenario 4: View Bookings

1. From dashboard, click "MY BOOKINGS"
2. View all bookings
3. Use filter to see only CANCELLED bookings
4. Click "REFRESH" to reload

## 📝 System Requirements

### Minimum Requirements
- **OS:** Windows 7/8/10/11, Linux, macOS
- **RAM:** 512 MB
- **Disk Space:** 100 MB
- **Java:** JDK 8 or higher

### Recommended Requirements
- **OS:** Windows 10/11, Ubuntu 20.04+, macOS 10.14+
- **RAM:** 1 GB or more
- **Disk Space:** 200 MB
- **Java:** JDK 11 or higher

## 🔐 Security Notes

For development/testing:
- Use the default admin credentials
- All passwords are stored in plain text (for learning purposes)

For production deployment:
- Implement password hashing (BCrypt, SHA-256)
- Use environment variables for sensitive data
- Implement proper session management
- Add input sanitization
- Use prepared statements (already implemented)

## 📚 Additional Resources

- Java Documentation: https://docs.oracle.com/en/java/
- Java Swing Tutorial: https://docs.oracle.com/javase/tutorial/uiswing/
- SQLite Documentation: https://www.sqlite.org/docs.html
- JDBC Tutorial: https://docs.oracle.com/javase/tutorial/jdbc/

## 💡 Tips

1. **Backup Database:** Regularly backup `reservation_system.db`
2. **Testing:** Use sample data for initial testing
3. **Logging:** Check console for error messages
4. **Updates:** Keep JDK and JDBC driver updated

## 🆘 Getting Help

If you encounter any issues:

1. Check the error message in the console
2. Verify all prerequisites are met
3. Review this setup guide
4. Check the README.md for additional information
5. Consult your internship coordinator

---

**Good luck with your internship project! 🚀**


