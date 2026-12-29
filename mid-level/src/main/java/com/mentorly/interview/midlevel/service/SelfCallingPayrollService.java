package com.mentorly.interview.midlevel.service;

import java.util.List;

import com.mentorly.interview.midlevel.dto.Payment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Question 3, weak: payAll calls pay on this object, not on the Spring proxy. */
@Service
public class SelfCallingPayrollService {

    private final AccountLedger ledger;

    public SelfCallingPayrollService(AccountLedger ledger) {
        this.ledger = ledger;
    }

    public void payAll(List<Payment> payments) {
        payments.forEach(payment -> this.pay(payment));
    }

    @Transactional
    public void pay(Payment payment) {
        ledger.withdraw(payment.from(), payment.amount());
        ledger.deposit(payment.to(), payment.amount());
    }
}
