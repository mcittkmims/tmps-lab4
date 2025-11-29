package com.tmps.strategy;

import com.tmps.domain.Ticket;

public class SimplePriorityStrategy implements PriorityStrategy {
    @Override
    public int computePriority(Ticket ticket) {
        return ticket.isVip() ? 1 : 2; // 1 = high, 2 = normal
    }
}
