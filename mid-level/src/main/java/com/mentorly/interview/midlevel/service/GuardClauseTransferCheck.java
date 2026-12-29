package com.mentorly.interview.midlevel.service;

import static com.mentorly.interview.midlevel.model.TransferDecision.ACCOUNT_NOT_FOUND;
import static com.mentorly.interview.midlevel.model.TransferDecision.APPROVED;
import static com.mentorly.interview.midlevel.model.TransferDecision.INSUFFICIENT_FUNDS;
import static com.mentorly.interview.midlevel.model.TransferDecision.INVALID_AMOUNT;

import java.math.BigDecimal;

import com.mentorly.interview.midlevel.entity.Account;
import com.mentorly.interview.midlevel.model.TransferDecision;

/** Question 5, strong: each problem leaves early, and the tests prove that the behavior is the same. */
public class GuardClauseTransferCheck implements TransferCheck {

    @Override
    public TransferDecision check(Account from, BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            return INVALID_AMOUNT;
        }
        if (from == null) {
            return ACCOUNT_NOT_FOUND;
        }
        if (from.getBalance().compareTo(amount) < 0) {
            return INSUFFICIENT_FUNDS;
        }
        return APPROVED;
    }
}
