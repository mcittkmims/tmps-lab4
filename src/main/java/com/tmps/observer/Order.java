package com.tmps.observer;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String id;
    private final String customerName;
    private double baseAmount;
    private double finalAmount;
    private OrderStatus status = OrderStatus.NEW;

    private final List<OrderObserver> observers = new ArrayList<>();

    public Order(String id, String customerName, double baseAmount) {
        this.id = id;
        this.customerName = customerName;
        this.baseAmount = baseAmount;
    }

    public String getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBaseAmount() {
        return baseAmount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    public void setStatus(OrderStatus newStatus) {
        OrderStatus oldStatus = this.status;
        this.status = newStatus;
        notifyObservers(oldStatus, newStatus);
    }

    private void notifyObservers(OrderStatus oldStatus, OrderStatus newStatus) {
        for (OrderObserver observer : observers) {
            observer.onStatusChanged(this, oldStatus, newStatus);
        }
    }

    @Override
    public String toString() {
        return "Order{id='" + id + "', customer='" + customerName + "', status=" + status +
               ", baseAmount=" + baseAmount + ", finalAmount=" + finalAmount + "}";
    }
}
