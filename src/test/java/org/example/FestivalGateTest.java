package org.example;

import org.junit.jupiter.api.Test;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import static org.junit.jupiter.api.Assertions.*;

class FestivalGateTest {

    @Test
    void addTicketQueue() {
        FestivalGate gate = new FestivalGate();
        Queue<TicketType> result = new LinkedList<>();
        gate.addTicketToQueue(TicketType.FULL);
        result.add(TicketType.FULL);
        assertEquals(result.size(), gate.getQueueSize());
    }

    @Test
    void getTicketQueueTest() {
        FestivalGate gate = new FestivalGate();
        List<TicketType> actual = new LinkedList<>();
        Queue<TicketType> result = new LinkedList<>();
        gate.addTicketToQueue(TicketType.FULL);
        gate.addTicketToQueue(TicketType.FULL_VIP);
        actual = gate.getTickets();
        result.add(TicketType.FULL);
        result.add(TicketType.FULL_VIP);
        assertEquals(result.size(), actual.size());
    }

    @Test
    void checkQueueTestIsNotEmpty() {
        FestivalGate gate = new FestivalGate();
        gate.addTicketToQueue(TicketType.FULL);
        assertFalse(gate.checkQueue());
    }

    @Test
    void checkQueueTestIsEmpty() {
        FestivalGate gate = new FestivalGate();
        assertTrue(gate.checkQueue());
    }

    @Test
    void checkQueueSizeTest() {
        FestivalGate gate = new FestivalGate();
        Queue<TicketType> result = new LinkedList<>();
        gate.addTicketToQueue(TicketType.FULL);
        gate.addTicketToQueue(TicketType.FULL_VIP);
        result.add(TicketType.FULL);
        result.add(TicketType.FULL_VIP);
        assertEquals(result.size(), gate.getQueueSize());
    }
}