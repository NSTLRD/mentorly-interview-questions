package com.mentorly.interview.midlevel.service;

import java.util.List;

import com.mentorly.interview.midlevel.dto.Payment;
import com.mentorly.interview.midlevel.exception.AuditException;
import org.springframework.stereotype.Service;

/** Question 3, strong: pay lives in another bean, so every call goes through its proxy. */
@Service
public class PayrollService {

    private final PaymentService paymentService;

    public PayrollService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void payAll(List<Payment> payments) throws AuditException {
        for (Payment payment : payments) {
            paymentService.pay(payment);
        }
    }
}
