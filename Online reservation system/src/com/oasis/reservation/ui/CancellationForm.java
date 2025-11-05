package com.oasis.reservation.ui;

import com.oasis.reservation.database.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CancellationForm extends JFrame {
    private JFrame parentFrame;
    private JTextField pnrField;
    private JButton searchButton, cancelButton, backButton;
    private JTable detailsTable;
    private DefaultTableModel tableModel;
    private String currentPNR = null;

    public CancellationForm(JFrame parent) {
        this.parentFrame = parent;
        
        setTitle("Railway Reservation System - Ticket Cancellation");
        setSize(700, 500);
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
        JLabel titleLabel = new JLabel("TICKET CANCELLATION");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(231, 76, 60));
        titleLabel.setBounds(200, 15, 400, 30);
        mainPanel.add(titleLabel);

        // Search Panel
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(null);
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBounds(50, 60, 600, 80);
        searchPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(52, 73, 94), 2), 
            "Enter PNR Number"));

        JLabel pnrLabel = new JLabel("PNR Number:");
        pnrLabel.setFont(new Font("Arial", Font.BOLD, 14));
        pnrLabel.setBounds(80, 30, 120, 25);
        searchPanel.add(pnrLabel);

        pnrField = new JTextField();
        pnrField.setBounds(200, 30, 180, 30);
        pnrField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchPanel.add(pnrField);

        searchButton = new JButton("SEARCH");
        searchButton.setBounds(400, 30, 120, 30);
        searchButton.setBackground(new Color(52, 152, 219));
        searchButton.setForeground(Color.BLACK);
        searchButton.setFont(new Font("Arial", Font.BOLD, 12));
        searchButton.setFocusPainted(false);
        searchButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchPanel.add(searchButton);

        mainPanel.add(searchPanel);

        // Details Panel with Table
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BorderLayout());
        detailsPanel.setBackground(Color.WHITE);
        detailsPanel.setBounds(50, 160, 600, 220);
        detailsPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(52, 73, 94), 2), 
            "Reservation Details"));

        String[] columnNames = {"Field", "Value"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        detailsTable = new JTable(tableModel);
        detailsTable.setRowHeight(25);
        detailsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        detailsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        detailsTable.getTableHeader().setBackground(new Color(52, 152, 219));
        detailsTable.getTableHeader().setForeground(Color.BLACK);
        
        JScrollPane scrollPane = new JScrollPane(detailsTable);
        detailsPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(detailsPanel);

        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(null);
        buttonPanel.setBackground(new Color(236, 240, 241));
        buttonPanel.setBounds(50, 400, 600, 50);

        cancelButton = new JButton("CANCEL TICKET");
        cancelButton.setBounds(150, 10, 150, 35);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 14));
        cancelButton.setBackground(new Color(231, 76, 60));
        cancelButton.setForeground(Color.BLACK);
        cancelButton.setFocusPainted(false);
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelButton.setEnabled(false);
        buttonPanel.add(cancelButton);

        backButton = new JButton("BACK");
        backButton.setBounds(320, 10, 150, 35);
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(new Color(149, 165, 166));
        backButton.setForeground(Color.BLACK);
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buttonPanel.add(backButton);

        mainPanel.add(buttonPanel);

        add(mainPanel);

        // Action Listeners
        searchButton.addActionListener(e -> searchReservation());
        cancelButton.addActionListener(e -> cancelReservation());
        backButton.addActionListener(e -> dispose());
        pnrField.addActionListener(e -> searchReservation());
    }

    private void searchReservation() {
        String pnr = pnrField.getText().trim().toUpperCase();

        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter PNR number!", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "SELECT * FROM reservations WHERE pnr_number = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, pnr);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                String status = rs.getString("status");
                
                if (status.equals("CANCELLED")) {
                    JOptionPane.showMessageDialog(this, 
                        "This ticket has already been cancelled!", 
                        "Already Cancelled", JOptionPane.WARNING_MESSAGE);
                    clearTable();
                    cancelButton.setEnabled(false);
                    currentPNR = null;
                    return;
                }

                // Display reservation details
                tableModel.setRowCount(0);
                tableModel.addRow(new Object[]{"PNR Number", rs.getString("pnr_number")});
                tableModel.addRow(new Object[]{"Passenger Name", rs.getString("passenger_name")});
                tableModel.addRow(new Object[]{"Age", rs.getInt("age")});
                tableModel.addRow(new Object[]{"Gender", rs.getString("gender")});
                tableModel.addRow(new Object[]{"Mobile", rs.getString("mobile")});
                tableModel.addRow(new Object[]{"Email", rs.getString("email")});
                tableModel.addRow(new Object[]{"Train Number", rs.getString("train_number")});
                tableModel.addRow(new Object[]{"Train Name", rs.getString("train_name")});
                tableModel.addRow(new Object[]{"Class", rs.getString("class_type")});
                tableModel.addRow(new Object[]{"Journey Date", rs.getString("journey_date")});
                tableModel.addRow(new Object[]{"From", rs.getString("from_place")});
                tableModel.addRow(new Object[]{"To", rs.getString("to_place")});
                tableModel.addRow(new Object[]{"Booking Date", rs.getString("booking_date")});
                tableModel.addRow(new Object[]{"Status", rs.getString("status")});

                currentPNR = pnr;
                cancelButton.setEnabled(true);

                JOptionPane.showMessageDialog(this, "Reservation found!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            } else {
                JOptionPane.showMessageDialog(this, 
                    "No reservation found with this PNR number!", 
                    "Not Found", JOptionPane.ERROR_MESSAGE);
                clearTable();
                cancelButton.setEnabled(false);
                currentPNR = null;
            }

            rs.close();
            pst.close();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cancelReservation() {
        if (currentPNR == null) {
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to cancel this ticket?\nPNR: " + currentPNR, 
            "Confirm Cancellation", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (choice == JOptionPane.YES_OPTION) {
            try {
                Connection conn = DatabaseConnection.getConnection();
                String query = "UPDATE reservations SET status = 'CANCELLED' WHERE pnr_number = ?";
                PreparedStatement pst = conn.prepareStatement(query);
                pst.setString(1, currentPNR);

                int rowsAffected = pst.executeUpdate();
                pst.close();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, 
                        "Ticket cancelled successfully!\nPNR: " + currentPNR + 
                        "\n\nRefund will be processed within 5-7 working days.", 
                        "Cancellation Successful", JOptionPane.INFORMATION_MESSAGE);
                    
                    clearTable();
                    pnrField.setText("");
                    cancelButton.setEnabled(false);
                    currentPNR = null;
                } else {
                    JOptionPane.showMessageDialog(this, "Cancellation failed!", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearTable() {
        tableModel.setRowCount(0);
    }
}


