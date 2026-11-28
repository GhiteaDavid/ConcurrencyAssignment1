package org.example;

public class FestivalAttendeeThread extends Thread {
    FestivalGate gate;
    TicketType ticket;

    public FestivalAttendeeThread(TicketType ticket, FestivalGate gate) {
        this.ticket = ticket;
        this.gate = gate;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(5000);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        gate.addTicketToQueue(ticket);
    }
}

