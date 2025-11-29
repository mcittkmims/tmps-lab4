package com.tmps.observer;

import com.tmps.domain.Ticket;

public interface TicketObserver {
    void onStatusChanged(Ticket ticket);
}
