package com.tmps.chain;

import com.tmps.observer.Order;
import com.tmps.observer.OrderStatus;
import java.util.Random;

public class PaymentHandler extends OrderHandler {

    private final Random random = new Random();

    @Override
    protected boolean process(Order order) {
        System.out.println("[Payment] Charging customer for " + order.getFinalAmount());

        boolean paymentSuccessful = random.nextDouble() > 0.15;

        if (!paymentSuccessful) {
            System.out.println("[Payment] Payment FAILED.");
            order.setStatus(OrderStatus.FAILED);
            return false;
        }

        System.out.println("[Payment] Payment SUCCESS.");
        order.setStatus(OrderStatus.PAID);
        return true;
    }
}
