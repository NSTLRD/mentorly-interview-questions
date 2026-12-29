package com.mentorly.interview.senior.modules.transfers.internal;

import java.math.BigDecimal;

/** Private to the module. Public in Java, but a test stops other modules from using it. */
public record DailyLimit(BigDecimal maximum) {

    public boolean allows(BigDecimal amount) {
        return amount.compareTo(maximum) <= 0;
    }
}
