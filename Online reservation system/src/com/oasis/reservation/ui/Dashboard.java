package com.oasis.reservation.ui;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {
    private String userName;
    private JButton reservationButton, cancellationButton, myBookingsButton, logoutButton;

    public Dashboard(String userName) {
        this.userName = userName;
        setTitle("Railway Reservation System - Dashboard");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        initComponents();
    }

    private void initComponents() {
        // Main Panel
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(44, 62, 80);
                Color color2 = new Color(52, 152, 219);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(null);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185, 200));
        headerPanel.setBounds(0, 0, 700, 80);
        headerPanel.setLayout(null);

        JLabel titleLabel = new JLabel("RAILWAY RESERVATION DASHBOARD");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBounds(120, 15, 500, 30);
        headerPanel.add(titleLabel);

        JLabel welcomeLabel = new JLabel("Welcome, " + userName);
        welcomeLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        welcomeLabel.setForeground(Color.BLACK);
        welcomeLabel.setBounds(250, 50, 300, 20);
        headerPanel.add(welcomeLabel);

        mainPanel.add(headerPanel);

        // Menu Panel
        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(new Color(255, 255, 255, 230));
        menuPanel.setBounds(100, 120, 500, 300);
        menuPanel.setLayout(null);
        menuPanel.setBorder(BorderFactory.createLineBorder(new Color(52, 73, 94), 2));

        // Create menu buttons
        reservationButton = createMenuButton("NEW RESERVATION", 150, 30, new Color(46, 204, 113));
        cancellationButton = createMenuButton("CANCEL TICKET", 150, 100, new Color(231, 76, 60));
        myBookingsButton = createMenuButton("MY BOOKINGS", 150, 170, new Color(52, 152, 219));
        logoutButton = createMenuButton("LOGOUT", 150, 240, new Color(149, 165, 166));

        menuPanel.add(reservationButton);
        menuPanel.add(cancellationButton);
        menuPanel.add(myBookingsButton);
        menuPanel.add(logoutButton);

        mainPanel.add(menuPanel);

        add(mainPanel);

        // Action Listeners
        reservationButton.addActionListener(e -> openReservationForm());
        cancellationButton.addActionListener(e -> openCancellationForm());
        myBookingsButton.addActionListener(e -> openMyBookings());
        logoutButton.addActionListener(e -> logout());
    }

    private JButton createMenuButton(String text, int x, int y, Color color) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 200, 45);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder());
        return button;
    }

    private void openReservationForm() {
        new ReservationForm(this, userName).setVisible(true);
    }

    private void openCancellationForm() {
        new CancellationForm(this).setVisible(true);
    }

    private void openMyBookings() {
        new MyBookingsForm(this).setVisible(true);
    }

    private void logout() {
        int choice = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to logout?", 
            "Logout Confirmation", 
            JOptionPane.YES_NO_OPTION);
        
        if (choice == JOptionPane.YES_OPTION) {
            new LoginForm().setVisible(true);
            dispose();
        }
    }
}


