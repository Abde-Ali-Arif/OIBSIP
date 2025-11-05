# Online Railway Reservation System

A comprehensive Java-based railway reservation system with a modern GUI interface for booking, managing, and canceling train tickets.

## 📋 Project Overview

This Online Reservation System is developed as part of the **OASIS Infobyte Java Development Internship**. It provides a complete solution for railway ticket booking with user authentication, reservation management, and ticket cancellation features.

## ✨ Features

### 1. **Login System**
- Secure user authentication with username and password
- User registration functionality
- Default admin account (username: `admin`, password: `admin123`)
- Form validation and error handling

### 2. **Reservation System**
- Complete passenger information form
- Train search functionality by train number
- Automatic train name population
- Multiple class types (Sleeper, AC 3-Tier, AC 2-Tier, AC 1st Class, General)
- Date picker for journey date
- Source and destination selection
- Automatic PNR generation
- Form validation for all fields

### 3. **Cancellation System**
- Search reservation by PNR number
- Display complete booking details
- Confirmation dialog before cancellation
- Update reservation status
- Prevents cancellation of already cancelled tickets

### 4. **Additional Features**
- View all bookings with filter options (All, Confirmed, Cancelled)
- Modern and intuitive GUI with gradient backgrounds
- Responsive forms with proper validation
- SQLite database for data persistence
- Pre-populated sample trains for testing

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- SQLite JDBC Driver

### Installation

1. **Clone or download this repository**

2. **Download SQLite JDBC Driver**
   - Download from: https://github.com/xerial/sqlite-jdbc/releases
   - Or use Maven/Gradle dependency:
   ```xml
   <dependency>
       <groupId>org.xerial</groupId>
       <artifactId>sqlite-jdbc</artifactId>
       <version>3.43.0.0</version>
   </dependency>
   ```

3. **Project Structure**
   ```
   OIBSIP/
   ├── src/
   │   └── com/
   │       └── oasis/
   │           └── reservation/
   │               ├── Main.java
   │               ├── database/
   │               │   └── DatabaseConnection.java
   │               ├── ui/
   │               │   ├── LoginForm.java
   │               │   ├── RegistrationForm.java
   │               │   ├── Dashboard.java
   │               │   ├── ReservationForm.java
   │               │   ├── CancellationForm.java
   │               │   └── MyBookingsForm.java
   │               └── utils/
   │                   └── PNRGenerator.java
   ├── lib/
   │   └── sqlite-jdbc-3.43.0.0.jar
   ├── README.md
   ├── compile.bat (Windows)
   └── run.bat (Windows)
   ```

## 🔨 Compilation and Execution

### Option 1: Using Command Line (Windows)

1. **Compile the project:**
   ```batch
   compile.bat
   ```

2. **Run the application:**
   ```batch
   run.bat
   ```

### Option 2: Using IDE (Eclipse/IntelliJ IDEA/NetBeans)

1. Import the project into your IDE
2. Add SQLite JDBC driver to the project classpath
3. Run `Main.java` as the main class

### Option 3: Manual Compilation

```bash
# Create lib directory and add SQLite JDBC driver
mkdir lib
# Download sqlite-jdbc jar to lib folder

# Compile
javac -cp ".;lib/sqlite-jdbc-3.43.0.0.jar" -d bin src/com/oasis/reservation/**/*.java

# Run
java -cp ".;bin;lib/sqlite-jdbc-3.43.0.0.jar" com.oasis.reservation.Main
```

**Note:** On Linux/Mac, replace semicolons (;) with colons (:) in classpath

## 📊 Database Schema

The system uses SQLite database with three main tables:

### 1. Users Table
- `id` (Primary Key)
- `username` (Unique)
- `password`
- `full_name`
- `email`

### 2. Trains Table
- `train_number` (Primary Key)
- `train_name`
- `source`
- `destination`

### 3. Reservations Table
- `pnr_number` (Primary Key)
- `passenger_name`
- `age`
- `gender`
- `mobile`
- `email`
- `train_number` (Foreign Key)
- `train_name`
- `class_type`
- `journey_date`
- `from_place`
- `to_place`
- `booking_date`
- `status` (CONFIRMED/CANCELLED)

## 🎯 Usage Guide

### 1. **First Time Login**
- Default credentials: 
  - Username: `admin`
  - Password: `admin123`
- Or click "REGISTER" to create a new account

### 2. **Making a Reservation**
1. Click "NEW RESERVATION" from the dashboard
2. Fill in passenger details:
   - Name, Age, Gender, Mobile, Email
3. Enter train number and click "Search"
4. Select class type and journey date
5. Choose source and destination
6. Click "INSERT" to complete booking
7. Save the generated PNR number

### 3. **Cancelling a Ticket**
1. Click "CANCEL TICKET" from the dashboard
2. Enter your PNR number
3. Click "SEARCH" to view booking details
4. Click "CANCEL TICKET" to cancel
5. Confirm cancellation in the dialog

### 4. **Viewing Bookings**
1. Click "MY BOOKINGS" from the dashboard
2. Use filter to view All, Confirmed, or Cancelled bookings
3. Click "REFRESH" to reload the data

## 🎨 Features Highlights

- **Modern UI Design**: Gradient backgrounds and professional color scheme
- **Form Validation**: Comprehensive validation for all input fields
- **Error Handling**: User-friendly error messages
- **Data Persistence**: All data stored in SQLite database
- **Sample Data**: Pre-loaded with sample trains for testing
- **PNR Generation**: Automatic unique PNR generation
- **Status Tracking**: Real-time booking status updates

## 📝 Sample Train Data

The system comes pre-loaded with these sample trains:

| Train Number | Train Name          | Route                  |
|--------------|---------------------|------------------------|
| 12345        | Rajdhani Express    | New Delhi → Mumbai     |
| 12346        | Shatabdi Express    | New Delhi → Chandigarh |
| 12347        | Duronto Express     | Mumbai → Kolkata       |
| 12348        | Garib Rath          | Chennai → Bangalore    |
| 12349        | Jan Shatabdi        | Bangalore → Hyderabad  |

## 🔒 Security Features

- Password-protected user accounts
- Input validation to prevent SQL injection
- Session management
- Unique username enforcement

## 🐛 Troubleshooting

### Database Error
- Ensure SQLite JDBC driver is in the classpath
- Check if `reservation_system.db` has write permissions

### Compilation Errors
- Verify JDK is properly installed
- Check JAVA_HOME environment variable
- Ensure all source files are present

### Runtime Errors
- Confirm SQLite JDBC driver version compatibility
- Check console for detailed error messages

## 📚 Technologies Used

- **Language**: Java
- **GUI Framework**: Java Swing
- **Database**: SQLite
- **JDBC Driver**: SQLite JDBC
- **IDE Compatible**: Eclipse, IntelliJ IDEA, NetBeans, VS Code

## 👨‍💻 Developer Information

- **Project**: Online Railway Reservation System
- **Internship**: OASIS Infobyte - Java Development
- **Version**: 1.0
- **Year**: 2025

## 📄 License

This project is developed for educational purposes as part of the OASIS Infobyte internship program.

## 🤝 Contributing

This is an internship project. For any suggestions or improvements, please feel free to fork and create pull requests.

## 📞 Support

For any queries or issues, please refer to the project documentation or contact your internship coordinator.

---

**Note**: This is a demonstration project for learning purposes. For production use, additional security measures and features should be implemented.

## 🎓 Learning Outcomes

Through this project, you will learn:
- Java Swing GUI development
- Database connectivity with JDBC
- CRUD operations
- Form validation and error handling
- User authentication
- MVC-like architecture
- Event-driven programming

---

**Happy Coding! 🚀**


