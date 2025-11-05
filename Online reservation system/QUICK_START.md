# 🚀 Quick Start Guide

Get your Railway Reservation System up and running in 5 minutes!

## ⚡ Quick Setup (3 Steps)

### Step 1: Download SQLite JDBC Driver

**Direct Download Link:**
👉 https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.43.0.0/sqlite-jdbc-3.43.0.0.jar

**Save to:** `lib/sqlite-jdbc-3.43.0.0.jar`

### Step 2: Compile

**Windows:**
```batch
compile.bat
```

**Linux/Mac:**
```bash
chmod +x compile.sh
./compile.sh
```

### Step 3: Run

**Windows:**
```batch
run.bat
```

**Linux/Mac:**
```bash
chmod +x run.sh
./run.sh
```

## 🎯 First Login

**Default Credentials:**
- Username: `admin`
- Password: `admin123`

## ✅ Quick Test

### Test Booking Flow (2 minutes)

1. **Login** with default credentials
2. Click **"NEW RESERVATION"**
3. Fill in these test details:
   - Name: `Test User`
   - Age: `25`
   - Gender: `Male`
   - Mobile: `9876543210`
   - Email: `test@example.com`
   - Train Number: `12345`
4. Click **"Search"** (Rajdhani Express will appear)
5. Select any class and date
6. Choose From: `New Delhi`, To: `Mumbai`
7. Click **"INSERT"**
8. **Save the PNR number!** (e.g., ABC1234567)

### Test Cancellation (1 minute)

1. Click **"BACK"** to dashboard
2. Click **"CANCEL TICKET"**
3. Enter the PNR from above
4. Click **"SEARCH"**
5. Review details
6. Click **"CANCEL TICKET"**
7. Click **"OK"** to confirm

### View Your Bookings

1. Return to dashboard
2. Click **"MY BOOKINGS"**
3. See all your reservations!

## 📋 Pre-loaded Test Data

**Available Trains:**
- `12345` - Rajdhani Express (New Delhi → Mumbai)
- `12346` - Shatabdi Express (New Delhi → Chandigarh)
- `12347` - Duronto Express (Mumbai → Kolkata)
- `12348` - Garib Rath (Chennai → Bangalore)
- `12349` - Jan Shatabdi (Bangalore → Hyderabad)

## 🆘 Common Issues

### Issue: "Cannot find sqlite-jdbc jar"
**Fix:** Download and place in `lib/` folder (see Step 1)

### Issue: "javac not recognized"
**Fix:** Install JDK and add to PATH
- Download: https://www.oracle.com/java/technologies/downloads/

### Issue: Permission denied (Linux/Mac)
**Fix:** 
```bash
chmod +x compile.sh run.sh
```

### Issue: Application won't start
**Fix:** Check if Java is installed:
```bash
java -version
```
Should show Java 8 or higher.

## 🎓 For Your Internship Presentation

### Key Features to Highlight:

1. ✅ **User Authentication System**
   - Secure login/registration
   - Form validation
   
2. ✅ **Reservation Module**
   - Complete booking system
   - Train search functionality
   - Automatic PNR generation
   
3. ✅ **Cancellation Module**
   - PNR lookup
   - Confirmation dialog
   - Status updates

4. ✅ **Additional Features**
   - View all bookings
   - Filter by status
   - Modern GUI design

### Demo Script:

```
1. Show login screen - Explain authentication
2. Register a new user - Show validation
3. Login and show dashboard - Explain navigation
4. Make a reservation - Show all fields and validation
5. View bookings - Show tabular display
6. Cancel a ticket - Show PNR lookup
7. Check status - Show it's cancelled
```

## 📝 Customization Tips

### Add More Trains:
Edit `DatabaseConnection.java` line 52-58 to add more trains.

### Change Colors:
Look for RGB values in UI files (e.g., `new Color(41, 128, 185)`)

### Modify Fields:
Update the form layouts in respective UI files.

## 📚 Full Documentation

For detailed information:
- **README.md** - Complete project documentation
- **SETUP_GUIDE.md** - Detailed setup instructions
- **PROJECT_STRUCTURE.md** - Code structure and architecture

## 💡 Pro Tips

1. **Always save PNR numbers** when booking
2. **Use the filter** in My Bookings to find tickets quickly
3. **Reset form** button clears all fields
4. **Train search** validates train numbers from database
5. **Backup database** file before making changes

## 🎉 You're All Set!

Your Railway Reservation System is ready for demonstration. Good luck with your OASIS Infobyte internship presentation! 🚀

---

**Need help?** Check SETUP_GUIDE.md for detailed troubleshooting.


