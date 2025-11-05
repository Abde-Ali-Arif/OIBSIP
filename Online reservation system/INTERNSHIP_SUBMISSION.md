# 📋 OASIS Infobyte - Java Development Internship
## Online Railway Reservation System - Project Submission

---

## 👨‍💻 Project Information

**Project Title:** Online Railway Reservation System  
**Internship:** OASIS Infobyte - Java Development  
**Technology Stack:** Java, Java Swing, SQLite, JDBC  
**Development Environment:** Cross-platform (Windows, Linux, macOS)  

---

## 📌 Project Overview

This project is a comprehensive **Railway Reservation System** that allows users to book, view, and cancel train tickets through an intuitive graphical user interface. The system includes user authentication, database management, and complete CRUD operations.

---

## ✨ Implemented Modules

### ✅ 1. Login Form Module
**Features:**
- Secure user authentication
- Username and password validation
- Database-driven authentication
- User registration functionality
- Form validation and error handling
- Default admin account access

**Files:** `LoginForm.java`, `RegistrationForm.java`

### ✅ 2. Reservation System Module
**Features:**
- Complete passenger information form
- Train search by train number
- Automatic train name population
- Multiple class types (Sleeper, AC tiers, General)
- Date selection with calendar picker
- Source and destination selection
- Automatic PNR generation
- Comprehensive form validation
- Email and mobile number validation
- Age validation (1-120)

**Files:** `ReservationForm.java`, `PNRGenerator.java`

### ✅ 3. Cancellation Form Module
**Features:**
- PNR-based ticket search
- Complete reservation details display
- Confirmation dialog before cancellation
- Status update to CANCELLED
- Prevention of duplicate cancellations
- Refund information display

**Files:** `CancellationForm.java`

### ✅ 4. Additional Features (Bonus)
**Features:**
- Dashboard with navigation menu
- View all bookings with filtering
- Filter by status (All/Confirmed/Cancelled)
- Tabular data display
- Refresh functionality
- Modern gradient UI design
- User session management

**Files:** `Dashboard.java`, `MyBookingsForm.java`

---

## 🗄️ Database Design

**Database Engine:** SQLite  
**Database File:** `reservation_system.db` (auto-generated)

**Schema:**

### Table 1: users
| Column    | Type    | Constraints      |
|-----------|---------|------------------|
| id        | INTEGER | PRIMARY KEY      |
| username  | TEXT    | UNIQUE, NOT NULL |
| password  | TEXT    | NOT NULL         |
| full_name | TEXT    | NOT NULL         |
| email     | TEXT    | NOT NULL         |

### Table 2: trains
| Column        | Type | Constraints  |
|---------------|------|--------------|
| train_number  | TEXT | PRIMARY KEY  |
| train_name    | TEXT | NOT NULL     |
| source        | TEXT | NOT NULL     |
| destination   | TEXT | NOT NULL     |

### Table 3: reservations
| Column         | Type    | Constraints  |
|----------------|---------|--------------|
| pnr_number     | TEXT    | PRIMARY KEY  |
| passenger_name | TEXT    | NOT NULL     |
| age            | INTEGER | NOT NULL     |
| gender         | TEXT    | NOT NULL     |
| mobile         | TEXT    | NOT NULL     |
| email          | TEXT    | NOT NULL     |
| train_number   | TEXT    | FOREIGN KEY  |
| train_name     | TEXT    | NOT NULL     |
| class_type     | TEXT    | NOT NULL     |
| journey_date   | TEXT    | NOT NULL     |
| from_place     | TEXT    | NOT NULL     |
| to_place       | TEXT    | NOT NULL     |
| booking_date   | TEXT    | NOT NULL     |
| status         | TEXT    | DEFAULT CONFIRMED |

---

## 🎨 User Interface Highlights

**Design Principles:**
- Modern gradient backgrounds
- Consistent color scheme
- Intuitive navigation
- Clear error messages
- Professional look and feel

**Color Palette:**
- Primary: Blue (#2980B9)
- Success: Green (#2ECC71)
- Danger: Red (#E74C3C)
- Warning: Orange (#F39C12)
- Neutral: Gray (#95A5A6)

**Components Used:**
- JFrame for windows
- JPanel for containers
- JTextField for text input
- JComboBox for dropdowns
- JButton for actions
- JTable for data display
- JSpinner for date selection

---

## 🔐 Security Features

1. **Authentication:** Secure login system
2. **Validation:** Input validation on all forms
3. **SQL Injection Prevention:** Prepared statements
4. **Unique Constraints:** Prevent duplicates
5. **Error Handling:** Comprehensive exception handling

---

## 📁 Project Structure

```
OIBSIP/
├── src/                           # Source code
│   └── com/oasis/reservation/
│       ├── Main.java             # Entry point
│       ├── database/
│       │   └── DatabaseConnection.java
│       ├── ui/
│       │   ├── LoginForm.java
│       │   ├── RegistrationForm.java
│       │   ├── Dashboard.java
│       │   ├── ReservationForm.java
│       │   ├── CancellationForm.java
│       │   └── MyBookingsForm.java
│       └── utils/
│           └── PNRGenerator.java
│
├── lib/                          # Libraries
│   └── sqlite-jdbc-3.43.0.0.jar
│
├── compile.bat / compile.sh      # Compilation scripts
├── run.bat / run.sh              # Execution scripts
│
└── Documentation/
    ├── README.md                 # Main documentation
    ├── SETUP_GUIDE.md           # Setup instructions
    ├── QUICK_START.md           # Quick start guide
    ├── PROJECT_STRUCTURE.md     # Architecture docs
    └── INTERNSHIP_SUBMISSION.md # This file
```

---

## 🚀 How to Run

### Prerequisites:
- Java JDK 8 or higher
- SQLite JDBC Driver (included in lib/)

### Steps:
1. **Compile:** Run `compile.bat` (Windows) or `./compile.sh` (Linux/Mac)
2. **Execute:** Run `run.bat` (Windows) or `./run.sh` (Linux/Mac)
3. **Login:** Use default credentials (admin/admin123) or register

---

## 🧪 Testing Scenarios

### Test Case 1: User Registration
1. Click "REGISTER"
2. Fill all fields
3. Verify validation works
4. Check duplicate username prevention
5. Confirm successful registration

### Test Case 2: Ticket Booking
1. Login to system
2. Click "NEW RESERVATION"
3. Enter passenger details
4. Search train number
5. Complete booking
6. Verify PNR generation

### Test Case 3: Ticket Cancellation
1. Note PNR from booking
2. Go to cancellation form
3. Search by PNR
4. Verify details displayed
5. Confirm cancellation
6. Check status updated

### Test Case 4: View Bookings
1. Access "MY BOOKINGS"
2. Verify all bookings displayed
3. Test filter functionality
4. Check data accuracy

---

## 📊 Technical Specifications

**Programming Language:** Java SE 8+  
**GUI Framework:** Swing (javax.swing)  
**Database:** SQLite 3  
**JDBC Driver:** org.sqlite.JDBC v3.43.0.0  
**Architecture Pattern:** Layered (UI → Database)  
**Design Pattern:** Singleton (Database Connection)  

**Key Java Concepts Used:**
- Object-Oriented Programming
- Event-Driven Programming
- Exception Handling
- JDBC Connectivity
- Swing Components
- Layout Managers
- MVC-like Separation

---

## 🎯 Project Requirements Met

| Requirement | Status | Implementation |
|------------|--------|----------------|
| Login Form | ✅ Complete | LoginForm.java with authentication |
| Reservation System | ✅ Complete | ReservationForm.java with validation |
| Cancellation Form | ✅ Complete | CancellationForm.java with PNR lookup |
| Database Integration | ✅ Complete | SQLite with 3 tables |
| Form Validation | ✅ Complete | All forms have validation |
| Error Handling | ✅ Complete | Try-catch blocks throughout |
| User-Friendly UI | ✅ Complete | Modern Swing interface |
| Data Persistence | ✅ Complete | SQLite database |

---

## 🌟 Additional Features (Beyond Requirements)

1. **User Registration System**
2. **Dashboard Navigation**
3. **View All Bookings Feature**
4. **Filter Functionality**
5. **Modern UI Design**
6. **Sample Data Pre-loaded**
7. **Cross-platform Scripts**
8. **Comprehensive Documentation**
9. **Quick Start Guide**
10. **PNR Generator Utility**

---

## 📈 Learning Outcomes

Through this project, I have demonstrated proficiency in:

1. **Java Programming:** OOP concepts, exception handling, collections
2. **GUI Development:** Swing components, event listeners, layouts
3. **Database Management:** SQL queries, JDBC, database design
4. **Software Engineering:** Project structure, documentation, testing
5. **Problem Solving:** Form validation, error handling, user experience
6. **Code Organization:** Package structure, modular design, separation of concerns

---

## 📝 Code Statistics

- **Total Classes:** 8
- **Total Lines of Code:** ~2000+
- **Total Files:** 15+ (including docs)
- **Packages:** 3 (database, ui, utils)
- **Database Tables:** 3
- **UI Forms:** 6

---

## 🎓 Conclusion

This Online Railway Reservation System successfully implements all required modules with additional enhancements. The system provides a complete solution for railway ticket booking with:

- ✅ Secure user authentication
- ✅ Comprehensive booking system
- ✅ Efficient cancellation process
- ✅ Modern user interface
- ✅ Robust database integration
- ✅ Complete documentation

The project demonstrates proficiency in Java development, GUI programming, database management, and software engineering best practices.

---

## 📧 Submission Checklist

- ✅ All source code files
- ✅ Compilation scripts (Windows & Linux/Mac)
- ✅ Execution scripts
- ✅ README documentation
- ✅ Setup guide
- ✅ Quick start guide
- ✅ Project structure documentation
- ✅ This submission document
- ✅ Database schema
- ✅ Test data included

---

## 🙏 Acknowledgments

**OASIS Infobyte** - For providing this internship opportunity and project guidelines.

---

**Project Status:** ✅ **COMPLETE AND READY FOR SUBMISSION**

**Date:** October 2025

---

*This project was developed as part of the OASIS Infobyte Java Development Internship program.*


