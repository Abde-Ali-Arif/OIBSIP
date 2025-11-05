package com.oasis.reservation.ui;

import com.oasis.reservation.database.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MyBookingsForm extends JFrame {
    private JFrame parentFrame;
    private JTable bookingsTable;
    private DefaultTableModel tableModel;
    private JButton refreshButton, backButton;
    private JComboBox<String> filterCombo;

    public MyBookingsForm(JFrame parent) {
        this.parentFrame = parent;
        
        setTitle("Railway Reservation System - My Bookings");
        setSize(1000, 600);
        setLocationRelativeTo(parent);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        loadBookings("ALL");
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(new Color(236, 240, 241));

        // Title
        JLabel titleLabel = new JLabel("MY BOOKINGS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(41, 128, 185));
        titleLabel.setBounds(380, 15, 300, 30);
        mainPanel.add(titleLabel);

        // Filter Panel
        JPanel filterPanel = new JPanel();
        filterPanel.setLayout(null);
        filterPanel.setBackground(Color.WHITE);
        filterPanel.setBounds(50, 60, 900, 60);
        filterPanel.setBorder(BorderFactory.createLineBorder(new Color(52, 73, 94), 2));

        JLabel filterLabel = new JLabel("Filter by Status:");
        filterLabel.setFont(new Font("Arial", Font.BOLD, 13));
        filterLabel.setBounds(30, 20, 120, 25);
        filterPanel.add(filterLabel);

        filterCombo = new JComboBox<>(new String[]{"ALL", "CONFIRMED", "CANCELLED"});
        filterCombo.setBounds(150, 20, 150, 25);
        filterPanel.add(filterCombo);

        refreshButton = new JButton("REFRESH");
        refreshButton.setBounds(320, 15, 120, 30);
        refreshButton.setBackground(new Color(52, 152, 219));
        refreshButton.setForeground(Color.BLACK);
        refreshButton.setFont(new Font("Arial", Font.BOLD, 12));
        refreshButton.setFocusPainted(false);
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        filterPanel.add(refreshButton);

        backButton = new JButton("BACK");
        backButton.setBounds(760, 15, 120, 30);
        backButton.setBackground(new Color(149, 165, 166));
        backButton.setForeground(Color.BLACK);
        backButton.setFont(new Font("Arial", Font.BOLD, 12));
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        filterPanel.add(backButton);

        mainPanel.add(filterPanel);

        // Table Panel
        JPanel tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBounds(50, 140, 900, 400);
        tablePanel.setBorder(BorderFactory.createLineBorder(new Color(52, 73, 94), 2));

        String[] columnNames = {"PNR", "Passenger", "Train", "Class", "From", "To", 
                                "Journey Date", "Booking Date", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookingsTable = new JTable(tableModel);
        bookingsTable.setRowHeight(25);
        bookingsTable.setFont(new Font("Arial", Font.PLAIN, 11));
        bookingsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        bookingsTable.getTableHeader().setBackground(new Color(52, 152, 219));
        bookingsTable.getTableHeader().setForeground(Color.WHITE);
        
        // Set column widths
        bookingsTable.getColumnModel().getColumn(0).setPreferredWidth(100);
        bookingsTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        bookingsTable.getColumnModel().getColumn(2).setPreferredWidth(150);
        bookingsTable.getColumnModel().getColumn(3).setPreferredWidth(80);
        bookingsTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        bookingsTable.getColumnModel().getColumn(5).setPreferredWidth(100);
        bookingsTable.getColumnModel().getColumn(6).setPreferredWidth(100);
        bookingsTable.getColumnModel().getColumn(7).setPreferredWidth(100);
        bookingsTable.getColumnModel().getColumn(8).setPreferredWidth(100);

        JScrollPane scrollPane = new JScrollPane(bookingsTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(tablePanel);

        add(mainPanel);

        // Action Listeners
        refreshButton.addActionListener(e -> loadBookings((String) filterCombo.getSelectedItem()));
        filterCombo.addActionListener(e -> loadBookings((String) filterCombo.getSelectedItem()));
        backButton.addActionListener(e -> dispose());
    }

    private void loadBookings(String filter) {
        tableModel.setRowCount(0);

        try {
            Connection conn = DatabaseConnection.getConnection();
            String query;
            PreparedStatement pst;

            if (filter.equals("ALL")) {
                query = "SELECT * FROM reservations ORDER BY booking_date DESC";
                pst = conn.prepareStatement(query);
            } else {
                query = "SELECT * FROM reservations WHERE status = ? ORDER BY booking_date DESC";
                pst = conn.prepareStatement(query);
                pst.setString(1, filter);
            }

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Object[] row = {
                    rs.getString("pnr_number"),
                    rs.getString("passenger_name"),
                    rs.getString("train_number") + " - " + rs.getString("train_name"),
                    rs.getString("class_type"),
                    rs.getString("from_place"),
                    rs.getString("to_place"),
                    rs.getString("journey_date"),
                    rs.getString("booking_date"),
                    rs.getString("status")
                };
                tableModel.addRow(row);
            }

            rs.close();
            pst.close();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}


