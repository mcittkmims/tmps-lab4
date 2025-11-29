package com.tmps.chain;

import com.tmps.domain.Status;
import com.tmps.domain.Ticket;

public class Level2Support extends SupportHandler {
    @Override
    protected boolean process(Ticket ticket, int priority) {
        if (priority <= 1 && priority > 0) {
            System.out.println("L2 handled ticket: " + ticket.getTitle());
            ticket.setStatus(Status.RESOLVED);
            return true;
        }
        System.out.println("L2 escalates: " + ticket.getTitle());
        return false;
    }
}
