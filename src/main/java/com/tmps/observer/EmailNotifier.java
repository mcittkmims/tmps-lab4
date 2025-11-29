package com.tmps.observer;

import com.tmps.domain.Ticket;

public class EmailNotifier implements TicketObserver {
    @Override
    public void onStatusChanged(Ticket ticket) {
        System.out.println("[Email] Ticket '" + ticket.getTitle() +
                "' changed to " + ticket.getStatus());
    }
}
