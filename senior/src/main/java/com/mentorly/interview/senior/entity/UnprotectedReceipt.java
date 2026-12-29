package com.mentorly.interview.senior.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

/** Question 1, weak: a table that remembers the key, without a unique constraint. */
@Entity
public class UnprotectedReceipt {

    @Id
    @GeneratedValue
    private Long id;

    private String idempotencyKey;

    protected UnprotectedReceipt() {
    }

    public UnprotectedReceipt(String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
    }
}
