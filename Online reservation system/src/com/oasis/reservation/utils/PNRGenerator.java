package com.oasis.reservation.utils;

import java.util.Random;

public class PNRGenerator {
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int PNR_LENGTH = 10;
    private static final Random random = new Random();

    public static String generatePNR() {
        StringBuilder pnr = new StringBuilder();
        
        // First 3 characters are letters
        for (int i = 0; i < 3; i++) {
            int index = random.nextInt(26);
            pnr.append((char) ('A' + index));
        }
        
        // Next 7 characters are numbers
        for (int i = 0; i < 7; i++) {
            pnr.append(random.nextInt(10));
        }
        
        return pnr.toString();
    }

    // Alternative method with timestamp for uniqueness
    public static String generateUniquePNR() {
        long timestamp = System.currentTimeMillis();
        String timeStr = String.valueOf(timestamp);
        String suffix = timeStr.substring(timeStr.length() - 7);
        
        StringBuilder pnr = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            int index = random.nextInt(26);
            pnr.append((char) ('A' + index));
        }
        pnr.append(suffix);
        
        return pnr.toString();
    }
}


