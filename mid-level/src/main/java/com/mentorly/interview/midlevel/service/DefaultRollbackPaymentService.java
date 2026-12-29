package com.mentorly.interview.midlevel.service;

import com.mentorly.interview.midlevel.dto.Payment;
import com.mentorly.interview.midlevel.exception.AuditException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Question 3, weak: AuditException is checked, so Spring commits half of the payment. */
@Service
public class DefaultRollbackPaymentService {

    private final AccountLedger ledger;
    private final AuditLog audit;

    public DefaultRollbackPaymentService(AccountLedger ledger, AuditLog audit) {
        this.ledger = ledger;
        this.audit = audit;
    }

    @Transactional
    public void pay(Payment payment) throws AuditException {
        ledger.withdraw(payment.from(), payment.amount());
        audit.record(payment);
        ledger.deposit(payment.to(), payment.amount());
    }
}
