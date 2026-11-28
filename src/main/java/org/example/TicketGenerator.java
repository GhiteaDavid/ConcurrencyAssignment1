package org.example;

import java.util.concurrent.ThreadLocalRandom;

public class TicketGenerator {
    public TicketType generateTicket() {
        TicketType[] tickets = TicketType.values();

        int random = ThreadLocalRandom.current().nextInt(tickets.length);
        return tickets[random];
    }
}
