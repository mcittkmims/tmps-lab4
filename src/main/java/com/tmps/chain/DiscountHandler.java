package com.tmps.chain;

import com.tmps.observer.Order;
import com.tmps.strategy.PricingStrategy;

public class DiscountHandler extends OrderHandler {

    private PricingStrategy strategy;

    public DiscountHandler(PricingStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    protected boolean process(Order order) {
        double discoundted = strategy.calculateTotal(order.getBaseAmount());
        System.out.println("[Discount] Discounting from " + order.getBaseAmount() + " to " + discoundted);
        order.setFinalAmount(discoundted);
        return true;
    }
}
