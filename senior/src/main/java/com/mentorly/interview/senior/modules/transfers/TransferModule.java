package com.mentorly.interview.senior.modules.transfers;

import java.math.BigDecimal;

import com.mentorly.interview.senior.modules.transfers.internal.DailyLimit;

/** Question 5: the only door into the transfers module. */
public class TransferModule {

    private final DailyLimit limit = new DailyLimit(new BigDecimal("1000"));

    public boolean canSend(BigDecimal amount) {
        return limit.allows(amount);
    }
}
