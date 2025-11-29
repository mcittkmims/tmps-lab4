package com.tmps.chain;

import com.tmps.domain.Ticket;

public abstract class SupportHandler implements Handler{
    private Handler next;

    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }

    public final void handle(Ticket ticket, int priority) {
        if (!process(ticket, priority) && next != null) {
            next.handle(ticket, priority);
        }
    }

    protected abstract boolean process(Ticket ticket, int priority);
}
