package com.oasis.reservation.ui;

import com.oasis.reservation.database.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RegistrationForm extends JFrame {
    private JTextField usernameField, fullNameField, emailField;
    private JPasswordField passwordField, confirmPasswordField;
    private JButton registerButton, cancelButton;
    private JFrame parentFrame;

    public RegistrationForm(JFrame parent) {
        this.parentFrame = parent;
        setTitle("User Registration");
        setSize(450, 500);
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
        JLabel titleLabel = new JLabel("Create New Account");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(41, 128, 185));
        titleLabel.setBounds(100, 20, 250, 30);
        mainPanel.add(titleLabel);

        int yPos = 70;
        int fieldWidth = 300;
        int fieldHeight = 30;
        int leftMargin = 75;

        // Full Name
        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 13));
        nameLabel.setBounds(leftMargin, yPos, 100, 20);
        mainPanel.add(nameLabel);

        fullNameField = new JTextField();
        fullNameField.setBounds(leftMargin, yPos + 22, fieldWidth, fieldHeight);
        mainPanel.add(fullNameField);

        // Email
        yPos += 70;
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 13));
        emailLabel.setBounds(leftMargin, yPos, 100, 20);
        mainPanel.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(leftMargin, yPos + 22, fieldWidth, fieldHeight);
        mainPanel.add(emailField);

        // Username
        yPos += 70;
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 13));
        userLabel.setBounds(leftMargin, yPos, 100, 20);
        mainPanel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(leftMargin, yPos + 22, fieldWidth, fieldHeight);
        mainPanel.add(usernameField);

        // Password
        yPos += 70;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 13));
        passLabel.setBounds(leftMargin, yPos, 100, 20);
        mainPanel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(leftMargin, yPos + 22, fieldWidth, fieldHeight);
        mainPanel.add(passwordField);

        // Confirm Password
        yPos += 70;
        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setFont(new Font("Arial", Font.BOLD, 13));
        confirmLabel.setBounds(leftMargin, yPos, 150, 20);
        mainPanel.add(confirmLabel);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setBounds(leftMargin, yPos + 22, fieldWidth, fieldHeight);
        mainPanel.add(confirmPasswordField);

        // Buttons
        yPos += 70;
        registerButton = new JButton("REGISTER");
        registerButton.setBounds(leftMargin, yPos, 140, 35);
        registerButton.setFont(new Font("Arial", Font.BOLD, 13));
        registerButton.setBackground(new Color(46, 204, 113));
        registerButton.setForeground(Color.BLACK);
        registerButton.setFocusPainted(false);
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        mainPanel.add(registerButton);

        cancelButton = new JButton("CANCEL");
        cancelButton.setBounds(leftMargin + 160, yPos, 140, 35);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 13));
        cancelButton.setBackground(new Color(231, 76, 60));
        cancelButton.setForeground(Color.BLACK);
        cancelButton.setFocusPainted(false);
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        mainPanel.add(cancelButton);

        add(mainPanel);

        // Action Listeners
        registerButton.addActionListener(e -> performRegistration());
        cancelButton.addActionListener(e -> dispose());
    }

    private void performRegistration() {
        String fullName = fullNameField.getText().trim();
        String email = emailField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        // Validation
        if (fullName.isEmpty() || email.isEmpty() || username.isEmpty() || 
            password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address!", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password must be at least 6 characters!", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Insert into database
        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "INSERT INTO users (username, password, full_name, email) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, username);
            pst.setString(2, password);
            pst.setString(3, fullName);
            pst.setString(4, email);

            pst.executeUpdate();
            pst.close();

            JOptionPane.showMessageDialog(this, "Registration Successful!\nYou can now login.", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();

        } catch (SQLException ex) {
            if (ex.getMessage().contains("UNIQUE")) {
                JOptionPane.showMessageDialog(this, "Username already exists!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
            ex.printStackTrace();
        }
    }
}


