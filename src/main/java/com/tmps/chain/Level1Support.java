package com.tmps.chain;

import com.tmps.domain.Status;
import com.tmps.domain.Ticket;

public class Level1Support extends SupportHandler {
    @Override
    protected boolean process(Ticket ticket, int priority) {
        if (priority > 1) {
            System.out.println("L1 handled ticket: " + ticket.getTitle());
            ticket.setStatus(Status.RESOLVED);
            return true;
        }
        System.out.println("L1 escalates: " + ticket.getTitle());
        return false;
    }
}
