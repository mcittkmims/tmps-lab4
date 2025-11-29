package com.tmps.strategy;

public class BlackFridayStrategy implements PricingStrategy {

    @Override
    public double calculateTotal(double baseAmount) {
        double discounted = baseAmount * 0.8;
        return Math.max(discounted - 5.0, 0.0);
    }
}
