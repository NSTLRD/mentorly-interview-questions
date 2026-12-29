package com.mentorly.interview.midlevel.service;

import java.math.BigDecimal;

import com.mentorly.interview.midlevel.entity.Account;
import com.mentorly.interview.midlevel.exception.AccountNotFoundException;
import com.mentorly.interview.midlevel.repository.AccountRepository;
import org.springframework.stereotype.Component;

/** The two halves of a payment. It has no transaction of its own: the caller must open one. */
@Component
public class AccountLedger {

    private final AccountRepository accounts;

    public AccountLedger(AccountRepository accounts) {
        this.accounts = accounts;
    }

    public void withdraw(String customerId, BigDecimal amount) {
        Account account = find(customerId);
        account.withdraw(amount);
        accounts.save(account);
    }

    public void deposit(String customerId, BigDecimal amount) {
        Account account = find(customerId);
        account.deposit(amount);
        accounts.save(account);
    }

    private Account find(String customerId) {
        return accounts.findById(customerId).orElseThrow(() -> new AccountNotFoundException(customerId));
    }
}
