package com.oasis.reservation.ui;

import com.oasis.reservation.database.DatabaseConnection;
import com.oasis.reservation.utils.PNRGenerator;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ReservationForm extends JFrame {
    private JFrame parentFrame;
    private String userName;

    private JTextField nameField, ageField, mobileField, emailField, trainNumberField, trainNameField;
    private JComboBox<String> genderCombo, classCombo, fromCombo, toCombo;
    private JSpinner dateSpinner;
    private JButton insertButton, resetButton, backButton, searchTrainButton;

    public ReservationForm(JFrame parent, String userName) {
        this.parentFrame = parent;
        this.userName = userName;

        setTitle("Railway Reservation System - New Reservation");
        setSize(700, 650);
        setLocationRelativeTo(parent);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(new Color(236, 240, 241));

        // Title
        JLabel titleLabel = new JLabel("TRAIN TICKET RESERVATION");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(41, 128, 185));
        titleLabel.setBounds(180, 15, 400, 30);
        mainPanel.add(titleLabel);

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBackground(Color.WHITE);
        formPanel.setBounds(50, 60, 600, 480);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(52, 73, 94), 2));

        int yPos = 20;
        int labelX = 30;
        int fieldX = 180;
        int fieldWidth = 180;
        int rowHeight = 60;

        int leftLabelX = 30;
        int leftFieldX = 180;
        int rightLabelX = 320;
        int rightFieldX = 400;

        // Passenger Name
        addLabel(formPanel, "Passenger Name:", leftLabelX, yPos);
        nameField = new JTextField();
        nameField.setBounds(leftFieldX, yPos, 130, 30);
        formPanel.add(nameField);

        // Age
        addLabel(formPanel, "Age:", rightLabelX, yPos);
        ageField = new JTextField();
        ageField.setBounds(rightFieldX, yPos, 100, 30);
        formPanel.add(ageField);

        // Gender
        yPos += rowHeight;
        addLabel(formPanel, "Gender:", leftLabelX, yPos);
        genderCombo = new JComboBox<>(new String[] { "Male", "Female", "Other" });
        genderCombo.setBounds(leftFieldX, yPos, 130, 30);
        formPanel.add(genderCombo);

        // Mobile
        addLabel(formPanel, "Mobile:", rightLabelX, yPos);
        mobileField = new JTextField();
        mobileField.setBounds(rightFieldX, yPos, 100, 30);
        formPanel.add(mobileField);

        // Email
        yPos += rowHeight;
        addLabel(formPanel, "Email:", labelX, yPos);
        emailField = new JTextField();
        emailField.setBounds(fieldX, yPos, 380, 30);
        formPanel.add(emailField);

        // Train Number and Train Name
        yPos += rowHeight;

        int trainNumberFieldWidth = 120;
        int searchButtonWidth = 80;
        int spacing = 10;
        int trainNameLabelX = leftFieldX + trainNumberFieldWidth + searchButtonWidth + spacing + 10;
        int trainNameFieldX = trainNameLabelX + 90;

        addLabel(formPanel, "Train Number:", labelX, yPos);
        trainNumberField = new JTextField();
        trainNumberField.setBounds(leftFieldX, yPos, trainNumberFieldWidth, 30);
        formPanel.add(trainNumberField);

        searchTrainButton = new JButton("Search");
        searchTrainButton.setBounds(leftFieldX + trainNumberFieldWidth + spacing, yPos, searchButtonWidth, 30);
        searchTrainButton.setBackground(new Color(52, 152, 219));
        searchTrainButton.setForeground(Color.BLACK);
        searchTrainButton.setFocusPainted(false);
        formPanel.add(searchTrainButton);

        addLabel(formPanel, "Train Name:", trainNameLabelX, yPos);
        trainNameField = new JTextField();
        trainNameField.setBounds(trainNameFieldX, yPos, 120, 30);
        trainNameField.setEditable(false);
        trainNameField.setBackground(new Color(240, 240, 240));
        formPanel.add(trainNameField);

        // Class Type
        yPos += rowHeight;
        addLabel(formPanel, "Class Type:", labelX, yPos);
        classCombo = new JComboBox<>(new String[] { "Sleeper", "AC 3-Tier", "AC 2-Tier", "AC 1st Class", "General" });
        classCombo.setBounds(fieldX, yPos, fieldWidth, 30);
        formPanel.add(classCombo);

        // Journey Date
        addLabel(formPanel, "Journey Date:", labelX + 280, yPos);
        SpinnerDateModel dateModel = new SpinnerDateModel();
        dateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "dd/MM/yyyy");
        dateSpinner.setEditor(dateEditor);
        dateSpinner.setBounds(fieldX + 280, yPos, 100, 30);
        formPanel.add(dateSpinner);

        // From
        yPos += rowHeight;
        addLabel(formPanel, "From:", labelX, yPos);
        fromCombo = new JComboBox<>(new String[] { "New Delhi", "Mumbai", "Kolkata", "Chennai",
                "Bangalore", "Hyderabad", "Chandigarh", "Jaipur", "Pune", "Ahmedabad" });
        fromCombo.setBounds(fieldX, yPos, fieldWidth, 30);
        fromCombo.setEditable(true);
        formPanel.add(fromCombo);

        // To
        addLabel(formPanel, "To:", labelX + 280, yPos);
        toCombo = new JComboBox<>(new String[] { "New Delhi", "Mumbai", "Kolkata", "Chennai",
                "Bangalore", "Hyderabad", "Chandigarh", "Jaipur", "Pune", "Ahmedabad" });
        toCombo.setBounds(fieldX + 280, yPos, 100, 30);
        toCombo.setEditable(true);
        formPanel.add(toCombo);

        // Buttons
        yPos += 70;
        insertButton = new JButton("INSERT");
        insertButton.setBounds(150, yPos, 120, 40);
        insertButton.setFont(new Font("Arial", Font.BOLD, 14));
        insertButton.setBackground(new Color(46, 204, 113));
        insertButton.setForeground(Color.BLACK);
        insertButton.setFocusPainted(false);
        insertButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        formPanel.add(insertButton);

        resetButton = new JButton("RESET");
        resetButton.setBounds(280, yPos, 120, 40);
        resetButton.setFont(new Font("Arial", Font.BOLD, 14));
        resetButton.setBackground(new Color(243, 156, 18));
        resetButton.setForeground(Color.BLACK);
        resetButton.setFocusPainted(false);
        resetButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        formPanel.add(resetButton);

        backButton = new JButton("BACK");
        backButton.setBounds(410, yPos, 120, 40);
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(new Color(149, 165, 166));
        backButton.setForeground(Color.BLACK);
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        formPanel.add(backButton);

        mainPanel.add(formPanel);
        add(mainPanel);

        // Action Listeners
        searchTrainButton.addActionListener(e -> searchTrain());
        insertButton.addActionListener(e -> insertReservation());
        resetButton.addActionListener(e -> resetForm());
        backButton.addActionListener(e -> dispose());
    }

    private void addLabel(JPanel panel, String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setBounds(x, y, 140, 25);
        panel.add(label);
    }

    private void searchTrain() {
        String trainNumber = trainNumberField.getText().trim();

        if (trainNumber.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter train number!",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "SELECT * FROM trains WHERE train_number = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, trainNumber);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                trainNameField.setText(rs.getString("train_name"));
                JOptionPane.showMessageDialog(this, "Train found!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Train not found!",
                        "Error", JOptionPane.ERROR_MESSAGE);
                trainNameField.setText("");
            }

            rs.close();
            pst.close();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void insertReservation() {
        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String mobile = mobileField.getText().trim();
        String email = emailField.getText().trim();
        String trainNumber = trainNumberField.getText().trim();
        String trainName = trainNameField.getText().trim();

        if (name.isEmpty() || ageText.isEmpty() || mobile.isEmpty() || email.isEmpty() ||
                trainNumber.isEmpty() || trainName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
            if (age < 1 || age > 120) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid age (1-120)!",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!mobile.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid 10-digit mobile number!",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address!",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String pnr = PNRGenerator.generatePNR();
        String gender = (String) genderCombo.getSelectedItem();
        String classType = (String) classCombo.getSelectedItem();
        String from = (String) fromCombo.getSelectedItem();
        String to = (String) toCombo.getSelectedItem();
        java.util.Date journeyDate = (java.util.Date) dateSpinner.getValue();
        String journeyDateStr = new java.text.SimpleDateFormat("dd/MM/yyyy").format(journeyDate);
        String bookingDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "INSERT INTO reservations (pnr_number, passenger_name, age, gender, mobile, email, " +
                    "train_number, train_name, class_type, journey_date, from_place, to_place, booking_date, status) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, pnr);
            pst.setString(2, name);
            pst.setInt(3, age);
            pst.setString(4, gender);
            pst.setString(5, mobile);
            pst.setString(6, email);
            pst.setString(7, trainNumber);
            pst.setString(8, trainName);
            pst.setString(9, classType);
            pst.setString(10, journeyDateStr);
            pst.setString(11, from);
            pst.setString(12, to);
            pst.setString(13, bookingDate);
            pst.setString(14, "CONFIRMED");

            pst.executeUpdate();
            pst.close();

            JOptionPane.showMessageDialog(this,
                    "Reservation Successful!\n\nYour PNR Number: " + pnr +
                            "\n\nPlease save this PNR for future reference.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            resetForm();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        nameField.setText("");
        ageField.setText("");
        mobileField.setText("");
        emailField.setText("");
        trainNumberField.setText("");
        trainNameField.setText("");
        genderCombo.setSelectedIndex(0);
        classCombo.setSelectedIndex(0);
        fromCombo.setSelectedIndex(0);
        toCombo.setSelectedIndex(0);
        dateSpinner.setValue(new java.util.Date());
    }
}
