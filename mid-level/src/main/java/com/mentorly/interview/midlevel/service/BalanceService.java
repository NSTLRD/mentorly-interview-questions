package com.mentorly.interview.midlevel.service;

import java.math.BigDecimal;

import com.mentorly.interview.midlevel.entity.Account;
import com.mentorly.interview.midlevel.repository.AccountRepository;
import org.springframework.stereotype.Service;

/** Question 2, strong: the object is complete, or it does not exist. */
@Service
public class BalanceService {

    private final AccountRepository accounts;

    public BalanceService(AccountRepository accounts) {
        this.accounts = accounts;
    }

    public BigDecimal balanceOf(String customerId) {
        return accounts.findById(customerId).map(Account::getBalance).orElseThrow();
    }
}
