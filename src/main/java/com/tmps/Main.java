package com.tmps;

import com.tmps.chain.*;
import com.tmps.domain.Status;
import com.tmps.domain.Ticket;
import com.tmps.observer.EmailNotifier;
import com.tmps.observer.DashboardNotifier;
import com.tmps.strategy.PriorityStrategy;
import com.tmps.strategy.VipFirstPriorityStrategy;

public class Main {
    public static void main(String[] args) {
        // Strategy choice
        PriorityStrategy strategy = new VipFirstPriorityStrategy();

        // Chain of Responsibility
        Handler l1 = new Level1Support();
        Handler l2 = l1.setNext(new Level2Support());
        l2.setNext(new Level3Support());

        // Create ticket
        Ticket ticket = new Ticket("Cannot login", true); // VIP user
        ticket.addObserver(new EmailNotifier());          // OBSERVER
        ticket.addObserver(new DashboardNotifier());      // OBSERVER

        int priority = strategy.computePriority(ticket);  // STRATEGY
        System.out.println("Computed priority: " + priority);

        ticket.setStatus(Status.IN_PROGRESS);
        l1.handle(ticket, priority);                      // CHAIN
    }
}