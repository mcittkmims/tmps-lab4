package com.tmps.chain;

import com.tmps.domain.Status;
import com.tmps.domain.Ticket;

public class Level3Support extends SupportHandler {
    @Override
    protected boolean process(Ticket ticket, int priority) {
        System.out.println("L3 (last level) handled ticket: " + ticket.getTitle());
        ticket.setStatus(Status.RESOLVED);
        return true;
    }
}
