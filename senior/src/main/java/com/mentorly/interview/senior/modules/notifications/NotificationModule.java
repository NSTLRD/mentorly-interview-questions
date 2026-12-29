package com.mentorly.interview.senior.modules.notifications;

import java.math.BigDecimal;

import com.mentorly.interview.senior.modules.transfers.TransferModule;

/** Question 5: it talks to the other module through its door. */
public class NotificationModule {

    private final TransferModule transfers;

    public NotificationModule(TransferModule transfers) {
        this.transfers = transfers;
    }

    public String messageFor(BigDecimal amount) {
        return transfers.canSend(amount) ? "Transfer sent" : "Over your daily limit";
    }
}
