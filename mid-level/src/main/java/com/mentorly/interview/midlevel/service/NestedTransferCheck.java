package com.mentorly.interview.midlevel.service;

import static com.mentorly.interview.midlevel.model.TransferDecision.ACCOUNT_NOT_FOUND;
import static com.mentorly.interview.midlevel.model.TransferDecision.APPROVED;
import static com.mentorly.interview.midlevel.model.TransferDecision.INSUFFICIENT_FUNDS;
import static com.mentorly.interview.midlevel.model.TransferDecision.INVALID_AMOUNT;

import java.math.BigDecimal;

import com.mentorly.interview.midlevel.entity.Account;
import com.mentorly.interview.midlevel.model.TransferDecision;

/** Question 5, the starting point: correct, and hard to read. */
public class NestedTransferCheck implements TransferCheck {

    @Override
    public TransferDecision check(Account from, BigDecimal amount) {
        if (amount != null && amount.signum() > 0) {
            if (from != null) {
                if (from.getBalance().compareTo(amount) >= 0) {
                    return APPROVED;
                } else {
                    return INSUFFICIENT_FUNDS;
                }
            } else {
                return ACCOUNT_NOT_FOUND;
            }
        } else {
            return INVALID_AMOUNT;
        }
    }
}
