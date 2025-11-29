package com.tmps.strategy;

public class PercentageDiscountStrategy implements PricingStrategy {

    private final double percent;

    public PercentageDiscountStrategy(double percent) {
        this.percent = percent;
    }

    @Override
    public double calculateTotal(double baseAmount) {
        return baseAmount * (1.0 - percent);
    }
}
