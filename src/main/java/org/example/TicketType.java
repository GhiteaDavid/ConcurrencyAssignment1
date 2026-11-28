package org.example;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public enum TicketType {

    FULL("full"),
    FULL_VIP("full-vip"),
    FREE_PASS("free-pass"),
    ONE_DAY("one-day"),
    ONE_DAY_VIP("one-day-vip");

    private String name;

    TicketType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

}
