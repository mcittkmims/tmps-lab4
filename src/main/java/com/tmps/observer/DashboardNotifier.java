package com.tmps.observer;

import com.tmps.domain.Ticket;

public class DashboardNotifier implements TicketObserver {
    @Override
    public void onStatusChanged(Ticket ticket) {
        System.out.println("[Dashboard] Update ticket '" + ticket.getTitle() +
                "' status: " + ticket.getStatus());
    }
}
