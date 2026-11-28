package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FestivalStatisticsThreadTest {

    @Test
    void FestivalStatisticsThreadTest() {
        FestivalGate gate = new FestivalGate();
        FestivalStatisticsThread thread = new FestivalStatisticsThread(gate);
        gate.addTicketToQueue(TicketType.ONE_DAY);
        gate.addTicketToQueue(TicketType.FREE_PASS);
        gate.addTicketToQueue(TicketType.ONE_DAY);

        thread.start();

        try {
            thread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        assertEquals(2, thread.numberOfTickets.get(TicketType.ONE_DAY));
    }

}