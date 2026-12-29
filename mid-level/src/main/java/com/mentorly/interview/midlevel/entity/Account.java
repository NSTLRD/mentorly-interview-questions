package com.mentorly.interview.midlevel.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.mentorly.interview.midlevel.exception.InsufficientFundsException;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Account {

    @Id
    private String customerId;

    private BigDecimal balance;

    // Lazy by default: Hibernate loads the movements when somebody reads them
    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL)
    private List<Movement> movements = new ArrayList<>();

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

    public void addMovement(String description, BigDecimal amount) {
        movements.add(new Movement(this, description, amount));
    }

    public String getCustomerId() {
        return customerId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public List<Movement> getMovements() {
        return movements;
    }
}
