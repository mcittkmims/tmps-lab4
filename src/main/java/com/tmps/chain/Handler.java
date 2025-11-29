package com.tmps.chain;

import com.tmps.domain.Ticket;

public interface Handler {
    void handle(Ticket ticket, int priority);
    Handler setNext(Handler next);
}
