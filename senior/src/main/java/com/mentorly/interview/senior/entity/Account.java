package com.mentorly.interview.senior.entity;

import java.math.BigDecimal;

import com.mentorly.interview.senior.exception.InsufficientFundsException;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Version;

@Entity
public class Account {

    @Id
    private String customerId;

    private BigDecimal balance;

    // Two different transfers at the same time cannot both use the same balance
    @Version
    private Long version;

    protected Account() {
    }

    public Account(String customerId, BigDecimal balance) {
        this.customerId = customerId;
        this.balance = balance;
    }

    public void withdraw(BigDecimal amount) {
        if (balance.compareTo(amount) < 0) {
            throw new InsufficientFundsException();
        }
        balance = balance.subtract(amount);
    }

    public void deposit(BigDecimal amount) {
        balance = balance.add(amount);
    }

    public BigDecimal getBalance() {
        return balance;
    }
}
