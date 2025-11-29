package com.tmps.domain;

import com.tmps.observer.TicketObserver;
import java.util.*;

public class Ticket {
    private final String title;
    private final boolean vip;
    private Status status = Status.NEW;
    private final List<TicketObserver> observers = new ArrayList<>();

    public Ticket(String title, boolean vip) {
        this.title = title;
        this.vip = vip;
    }

    public String getTitle() { return title; }
    public boolean isVip() { return vip; }
    public Status getStatus() { return status; }

    public void addObserver(TicketObserver o) { observers.add(o); }

    public void setStatus(Status status) {
        this.status = status;
        notifyObservers();
    }

    private void notifyObservers() {
        for (TicketObserver o : observers) o.onStatusChanged(this);
    }
}
