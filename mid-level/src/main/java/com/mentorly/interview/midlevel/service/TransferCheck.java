package com.mentorly.interview.midlevel.service;

import java.math.BigDecimal;

import com.mentorly.interview.midlevel.entity.Account;
import com.mentorly.interview.midlevel.model.TransferDecision;

/** Question 5: three versions of one rule. */
public interface TransferCheck {

    TransferDecision check(Account from, BigDecimal amount);
}
