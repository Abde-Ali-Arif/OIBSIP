package com.oasis.reservation.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String DB_URL = "jdbc:sqlite:reservation_system.db";
    private static Connection connection = null;

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("org.sqlite.JDBC");
                connection = DriverManager.getConnection(DB_URL);
                initializeDatabase();
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }

    private static void initializeDatabase() {
        try (Statement stmt = connection.createStatement()) {
            // Create users table
            String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username TEXT UNIQUE NOT NULL," +
                    "password TEXT NOT NULL," +
                    "full_name TEXT NOT NULL," +
                    "email TEXT NOT NULL" +
                    ")";

            // Create trains table
            String createTrainsTable = "CREATE TABLE IF NOT EXISTS trains (" +
                    "train_number TEXT PRIMARY KEY," +
                    "train_name TEXT NOT NULL," +
                    "source TEXT NOT NULL," +
                    "destination TEXT NOT NULL" +
                    ")";

            // Create reservations table
            String createReservationsTable = "CREATE TABLE IF NOT EXISTS reservations (" +
                    "pnr_number TEXT PRIMARY KEY," +
                    "passenger_name TEXT NOT NULL," +
                    "age INTEGER NOT NULL," +
                    "gender TEXT NOT NULL," +
                    "mobile TEXT NOT NULL," +
                    "email TEXT NOT NULL," +
                    "train_number TEXT NOT NULL," +
                    "train_name TEXT NOT NULL," +
                    "class_type TEXT NOT NULL," +
                    "journey_date TEXT NOT NULL," +
                    "from_place TEXT NOT NULL," +
                    "to_place TEXT NOT NULL," +
                    "booking_date TEXT NOT NULL," +
                    "status TEXT DEFAULT 'CONFIRMED'," +
                    "FOREIGN KEY (train_number) REFERENCES trains(train_number)" +
                    ")";

            stmt.execute(createUsersTable);
            stmt.execute(createTrainsTable);
            stmt.execute(createReservationsTable);

            // Insert default admin user
            String insertAdmin = "INSERT OR IGNORE INTO users (username, password, full_name, email) " +
                    "VALUES ('admin', 'admin123', 'Administrator', 'admin@railway.com')";
            stmt.execute(insertAdmin);

            // Insert sample trains
            String[] sampleTrains = {
                "INSERT OR IGNORE INTO trains VALUES ('12345', 'Rajdhani Express', 'New Delhi', 'Mumbai')",
                "INSERT OR IGNORE INTO trains VALUES ('12346', 'Shatabdi Express', 'New Delhi', 'Chandigarh')",
                "INSERT OR IGNORE INTO trains VALUES ('12347', 'Duronto Express', 'Mumbai', 'Kolkata')",
                "INSERT OR IGNORE INTO trains VALUES ('12348', 'Garib Rath', 'Chennai', 'Bangalore')",
                "INSERT OR IGNORE INTO trains VALUES ('12349', 'Jan Shatabdi', 'Bangalore', 'Hyderabad')"
            };

            for (String train : sampleTrains) {
                stmt.execute(train);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


