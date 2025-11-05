package com.oasis.reservation;

import com.oasis.reservation.ui.LoginForm;

import javax.swing.*;

/**
 * Main entry point for the Railway Reservation System
 * 
 * @author OASIS Infobyte Intern
 * @version 1.0
 */
public class Main {
    public static void main(String[] args) {
        // Set System Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Run the application on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }
}


