package com.tmps.chain;

import com.tmps.observer.Order;

public abstract class OrderHandler implements Handler{

    private Handler next;

    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }

    public void handle(Order order) {
        boolean shouldContinue = process(order);
        if (shouldContinue && next != null) {
            next.handle(order);
        }
    }

    protected abstract boolean process(Order order);
}
