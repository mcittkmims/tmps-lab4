package com.tmps.chain;

import com.tmps.observer.Order;

public interface Handler {
    void handle(Order order);
    Handler setNext(Handler handler);
}
