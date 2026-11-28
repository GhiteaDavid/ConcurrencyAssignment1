package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;


public class FestivalStatisticsThread extends Thread {
    FestivalGate gate;

    public FestivalStatisticsThread(FestivalGate gate) {
        this.gate = gate;
    }

    HashMap<TicketType, Integer> numberOfTickets = new HashMap<TicketType, Integer>();

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (gate.checkQueue() == false) {
                List<TicketType> tickets = new ArrayList<TicketType>();
                tickets = gate.getTickets();
                for (TicketType ticket : tickets) {
                    if (numberOfTickets.containsKey(ticket)) {
                        numberOfTickets.put(ticket, numberOfTickets.get(ticket) + 1);
                    } else {
                        numberOfTickets.put(ticket, 1);
                    }
                }
            }
            for (TicketType ticket : numberOfTickets.keySet()) {
                System.out.println(numberOfTickets.get(ticket) + " " + ticket);
            }
        }
    }
}
