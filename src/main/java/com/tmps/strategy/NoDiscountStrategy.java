package com.tmps.strategy;

public class NoDiscountStrategy implements PricingStrategy {
    @Override
    public double calculateTotal(double baseAmount) {
        return baseAmount;
    }
}
