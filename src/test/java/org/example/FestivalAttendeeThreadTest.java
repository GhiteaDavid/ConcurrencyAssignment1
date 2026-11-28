package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FestivalAttendeeThreadTest {

    @Test
    void AttendeeThreadTest() {
        FestivalGate gate = new FestivalGate();
        FestivalAttendeeThread festivalAttendeeThread = new FestivalAttendeeThread(TicketType.FULL, gate);

        festivalAttendeeThread.start();
        try {
            festivalAttendeeThread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        assertEquals(1, gate.getQueueSize());
    }

}