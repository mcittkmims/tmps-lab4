package com.tmps.chain;

import com.tmps.observer.Order;
import com.tmps.observer.OrderStatus;

public class CompletionHandler extends OrderHandler {

    @Override
    protected boolean process(Order order) {
        System.out.println("[Completion] Finalizing order " + order.getId());
        order.setStatus(OrderStatus.COMPLETED);
        return true;
    }
}
