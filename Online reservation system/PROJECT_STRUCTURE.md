# Project Structure Documentation

## 📁 Directory Layout

```
OIBSIP/
│
├── src/                                    # Source code directory
│   └── com/
│       └── oasis/
│           └── reservation/
│               ├── Main.java              # Application entry point
│               │
│               ├── database/              # Database package
│               │   └── DatabaseConnection.java
│               │
│               ├── ui/                    # User Interface package
│               │   ├── LoginForm.java
│               │   ├── RegistrationForm.java
│               │   ├── Dashboard.java
│               │   ├── ReservationForm.java
│               │   ├── CancellationForm.java
│               │   └── MyBookingsForm.java
│               │
│               └── utils/                 # Utility classes
│                   └── PNRGenerator.java
│
├── lib/                                   # External libraries
│   ├── README.md                          # Download instructions
│   └── sqlite-jdbc-3.43.0.0.jar          # SQLite JDBC driver (to be downloaded)
│
├── bin/                                   # Compiled .class files (auto-generated)
│
├── reservation_system.db                  # SQLite database (auto-generated)
│
├── compile.bat                            # Windows compilation script
├── compile.sh                             # Linux/Mac compilation script
├── run.bat                                # Windows run script
├── run.sh                                 # Linux/Mac run script
│
├── README.md                              # Main project documentation
├── SETUP_GUIDE.md                         # Detailed setup instructions
├── PROJECT_STRUCTURE.md                   # This file
└── .gitignore                            # Git ignore rules
```

## 📦 Package Structure

### `com.oasis.reservation`
**Main Package** - Contains the application entry point

- **`Main.java`**
  - Main class with `main()` method
  - Initializes the application
  - Sets up Look and Feel
  - Launches LoginForm

### `com.oasis.reservation.database`
**Database Package** - Handles all database operations

- **`DatabaseConnection.java`**
  - Singleton pattern for database connection
  - Creates and initializes database schema
  - Provides connection instance to other classes
  - Pre-loads sample data (users and trains)

### `com.oasis.reservation.ui`
**User Interface Package** - Contains all GUI forms

- **`LoginForm.java`**
  - User authentication interface
  - Login validation
  - Navigation to RegistrationForm and Dashboard
  
- **`RegistrationForm.java`**
  - New user registration
  - Form validation
  - Duplicate username check
  
- **`Dashboard.java`**
  - Main menu after login
  - Navigation hub to all features
  - User session management
  
- **`ReservationForm.java`**
  - Ticket booking interface
  - Train search functionality
  - Form validation
  - PNR generation
  
- **`CancellationForm.java`**
  - Ticket cancellation interface
  - PNR lookup
  - Reservation details display
  - Cancellation confirmation
  
- **`MyBookingsForm.java`**
  - View all reservations
  - Filter by status
  - Tabular data display

### `com.oasis.reservation.utils`
**Utility Package** - Helper classes and utilities

- **`PNRGenerator.java`**
  - Generates unique PNR numbers
  - Format: 3 letters + 7 digits
  - Alternative timestamp-based generation

## 🗄️ Database Schema

### Tables

#### 1. **users**
Stores user account information
```sql
CREATE TABLE users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT UNIQUE NOT NULL,
    password TEXT NOT NULL,
    full_name TEXT NOT NULL,
    email TEXT NOT NULL
)
```

#### 2. **trains**
Stores train information
```sql
CREATE TABLE trains (
    train_number TEXT PRIMARY KEY,
    train_name TEXT NOT NULL,
    source TEXT NOT NULL,
    destination TEXT NOT NULL
)
```

#### 3. **reservations**
Stores booking information
```sql
CREATE TABLE reservations (
    pnr_number TEXT PRIMARY KEY,
    passenger_name TEXT NOT NULL,
    age INTEGER NOT NULL,
    gender TEXT NOT NULL,
    mobile TEXT NOT NULL,
    email TEXT NOT NULL,
    train_number TEXT NOT NULL,
    train_name TEXT NOT NULL,
    class_type TEXT NOT NULL,
    journey_date TEXT NOT NULL,
    from_place TEXT NOT NULL,
    to_place TEXT NOT NULL,
    booking_date TEXT NOT NULL,
    status TEXT DEFAULT 'CONFIRMED',
    FOREIGN KEY (train_number) REFERENCES trains(train_number)
)
```

## 🔄 Application Flow

```
[Start] → LoginForm
            ├─→ Register → RegistrationForm → LoginForm
            └─→ Login Success → Dashboard
                                    ├─→ New Reservation → ReservationForm
                                    ├─→ Cancel Ticket → CancellationForm
                                    ├─→ My Bookings → MyBookingsForm
                                    └─→ Logout → LoginForm
```

## 🎨 UI Components

### Color Scheme
- **Primary Blue**: RGB(41, 128, 185)
- **Success Green**: RGB(46, 204, 113)
- **Danger Red**: RGB(231, 76, 60)
- **Warning Orange**: RGB(243, 156, 18)
- **Info Blue**: RGB(52, 152, 219)
- **Neutral Gray**: RGB(149, 165, 166)

### Fonts
- **Title**: Arial, Bold, 24pt
- **Headers**: Arial, Bold, 14pt
- **Body**: Arial, Plain, 12-13pt
- **Buttons**: Arial, Bold, 12-14pt

## 🔐 Security Implementation

### Current Security Features
1. **Authentication**: Username/password validation
2. **Prepared Statements**: SQL injection prevention
3. **Input Validation**: Form field validation
4. **Unique Constraints**: Prevent duplicate usernames/PNRs

### Recommended Enhancements (For Production)
1. Password hashing (BCrypt)
2. Session tokens
3. HTTPS communication
4. Input sanitization
5. CAPTCHA for registration
6. Rate limiting
7. Password strength requirements
8. Two-factor authentication

## 📊 Class Diagram

```
Main
  └─→ LoginForm
        ├─→ RegistrationForm
        └─→ Dashboard
              ├─→ ReservationForm
              ├─→ CancellationForm
              └─→ MyBookingsForm

DatabaseConnection (Singleton)
  ↑ Used by all forms

PNRGenerator (Utility)
  ↑ Used by ReservationForm
```

## 🔌 External Dependencies

1. **Java Standard Library**
   - javax.swing.* (GUI components)
   - java.sql.* (Database connectivity)
   - java.awt.* (Graphics and layouts)
   - java.util.* (Utilities)

2. **SQLite JDBC Driver**
   - org.sqlite.JDBC
   - Version: 3.43.0.0
   - Required for database operations

## 📝 Code Conventions

### Naming Conventions
- **Classes**: PascalCase (e.g., LoginForm)
- **Methods**: camelCase (e.g., performLogin)
- **Variables**: camelCase (e.g., usernameField)
- **Constants**: UPPER_SNAKE_CASE (e.g., DB_URL)

### File Organization
- One public class per file
- File name matches class name
- Package declaration at top
- Imports grouped logically
- Class documentation with JavaDoc

## 🚀 Build Process

### Compilation Steps
1. Create `bin` directory for compiled classes
2. Add SQLite JDBC to classpath
3. Compile all .java files from `src` directory
4. Output .class files to `bin` directory

### Execution Steps
1. Set classpath to include:
   - Compiled classes (bin directory)
   - SQLite JDBC driver (lib directory)
2. Run Main class: `com.oasis.reservation.Main`
3. Application initializes database
4. GUI window appears

## 📈 Future Enhancements

### Potential Features
1. **Payment Gateway Integration**
2. **Email Notifications**
3. **SMS Alerts**
4. **Seat Selection**
5. **Waiting List Management**
6. **Fare Calculation**
7. **Multiple Payment Methods**
8. **Print/Download Tickets**
9. **User Profile Management**
10. **Admin Panel**
11. **Reports and Analytics**
12. **Train Schedule Management**

### Technical Improvements
1. **MVC Architecture**: Separate model, view, controller
2. **DAO Pattern**: Data Access Object for database operations
3. **Logging Framework**: Log4j or SLF4J
4. **Unit Testing**: JUnit tests
5. **Configuration Files**: Properties/YAML for settings
6. **Exception Handling**: Custom exception classes
7. **Multi-threading**: Async operations
8. **Connection Pooling**: For better performance

## 📚 Learning Resources

For understanding the codebase:

1. **Java Swing**: GUI components and event handling
2. **JDBC**: Database connectivity
3. **SQLite**: Database operations
4. **Design Patterns**: Singleton, MVC
5. **Event-Driven Programming**: Action listeners

---

**This structure provides a clear, modular, and maintainable codebase for the Railway Reservation System.**


