package com.tmps.chain;

import com.tmps.observer.Order;
import com.tmps.observer.OrderStatus;
import java.util.Random;

public class StockCheckHandler extends OrderHandler {

    private final Random random = new Random();

    @Override
    protected boolean process(Order order) {
        System.out.println("[StockCheck] Checking stock for order " + order.getId());

        boolean inStock = random.nextDouble() > 0.2; // 80% success rate

        if (!inStock) {
            System.out.println("[StockCheck] OUT OF STOCK. Failing order.");
            order.setStatus(OrderStatus.FAILED);
            return false;
        }

        System.out.println("[StockCheck] Stock OK.");
        order.setStatus(OrderStatus.VALIDATED);
        return true;
    }
}
