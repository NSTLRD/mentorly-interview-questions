package com.mentorly.interview.senior.entity;

import java.math.BigDecimal;

import com.mentorly.interview.senior.dto.TransferRequest;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

/** Question 1, strong: the unique constraint is what stops the second charge. */
@Entity
public class TransferReceipt {

    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false, unique = true)
    private String idempotencyKey;

    private String fromCustomer;
    private String toCustomer;
    private BigDecimal amount;

    protected TransferReceipt() {
    }

    public TransferReceipt(String idempotencyKey, TransferRequest request) {
        this.idempotencyKey = idempotencyKey;
        this.fromCustomer = request.from();
        this.toCustomer = request.to();
        this.amount = request.amount();
    }

    public boolean isFor(TransferRequest request) {
        return fromCustomer.equals(request.from())
                && toCustomer.equals(request.to())
                && amount.compareTo(request.amount()) == 0;
    }

    public Long getId() {
        return id;
    }
}
