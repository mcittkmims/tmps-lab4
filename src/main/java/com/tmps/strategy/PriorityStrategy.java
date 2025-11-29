package com.tmps.strategy;

import com.tmps.domain.Ticket;

public interface PriorityStrategy {
    int computePriority(Ticket ticket);
}
