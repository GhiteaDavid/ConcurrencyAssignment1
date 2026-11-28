package org.example;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FestivalGate {
    Queue<TicketType> queue = new LinkedList<TicketType>();

    public void addTicketToQueue(TicketType ticketType) {
        queue.add(ticketType);
    }

    public boolean checkQueue() {

        return queue.isEmpty();
    }

    public List<TicketType> getTickets() {

        List<TicketType> ticketList = new ArrayList<TicketType>();
        TicketType ticket = queue.poll();
        while (ticket != null) {
            ticketList.add(ticket);
            ticket = queue.poll();
        }
        return ticketList;
    }

    public int getQueueSize() {
        return queue.size();
    }


}
