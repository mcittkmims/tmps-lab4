package com.tmps;

import com.tmps.chain.*;
import com.tmps.observer.ConsoleObserver;
import com.tmps.observer.FileObserver;
import com.tmps.observer.Order;
import com.tmps.strategy.BlackFridayStrategy;
import com.tmps.strategy.PercentageDiscountStrategy;
import com.tmps.strategy.PricingStrategy;

public class Main {
    public static void main(String[] args) {
        Order order = new Order("ORD-1", "Alice", 100.0);

        order.addObserver(new ConsoleObserver());
        order.addObserver(new FileObserver());

        PricingStrategy strategy;

        boolean isBlackFriday = true;
        if (isBlackFriday) {
            strategy = new BlackFridayStrategy();
        } else {
            strategy = new PercentageDiscountStrategy(0.10);
        }


        Handler discoundHandler = new DiscountHandler(strategy);
        Handler stockCheck = new StockCheckHandler();
        Handler paymentHandler = new PaymentHandler();
        Handler completionHandler = new CompletionHandler();

        stockCheck
                .setNext(discoundHandler)
                .setNext(paymentHandler)
                .setNext(completionHandler);

        stockCheck.handle(order);

        System.out.println("Final order state: " + order);
    }
}