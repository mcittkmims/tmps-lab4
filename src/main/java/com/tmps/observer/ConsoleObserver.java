package com.tmps.observer;

public class ConsoleObserver implements OrderObserver {
    @Override
    public void onStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        System.out.println("═══════════════════════════════════════");
        System.out.println("[CONSOLE] Order Status Changed");
        System.out.println("  Order ID: " + order.getId());
        System.out.println("  Customer: " + order.getCustomerName());
        System.out.println("  Status: " + oldStatus + " → " + newStatus);
        System.out.println("  Amount: $" + order.getFinalAmount());
        System.out.println("═══════════════════════════════════════");
    }
}
