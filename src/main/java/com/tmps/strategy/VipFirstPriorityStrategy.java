package com.tmps.strategy;

import com.tmps.domain.Ticket;

public class VipFirstPriorityStrategy implements PriorityStrategy {
    @Override
    public int computePriority(Ticket ticket) {
        return ticket.isVip() ? 0 : 5; // VIPs are ultra-priority
    }
}
