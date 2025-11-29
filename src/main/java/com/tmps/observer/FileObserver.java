package com.tmps.observer;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileObserver implements OrderObserver {
    
    private static final String LOG_FILE = "order_status_log.txt";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    @Override
    public void onStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            String timestamp = LocalDateTime.now().format(formatter);
            writer.printf("[%s] Order: %s | Customer: %s | Status: %s → %s | Amount: $%.2f%n",
                    timestamp, order.getId(), order.getCustomerName(), 
                    oldStatus, newStatus, order.getFinalAmount());
            System.out.println("[FILE] Status change logged to " + LOG_FILE);
        } catch (IOException e) {
            System.err.println("[FILE] Error writing to log file: " + e.getMessage());
        }
    }
}
