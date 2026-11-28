package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicketGeneratorTest {
    @Test
    void TicketGeneratorTest() {
        TicketGenerator ticketGenerator = new TicketGenerator();
        TicketType result = ticketGenerator.generateTicket();
        assertNotNull(result);
    }

}