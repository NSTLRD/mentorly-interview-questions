package com.mentorly.interview.midlevel.service;

import java.math.BigDecimal;

import com.mentorly.interview.midlevel.entity.Account;
import com.mentorly.interview.midlevel.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/** Question 2, weak: only Spring can build a complete object. */
@Service
public class FieldInjectedBalanceService {

    @Autowired
    private AccountRepository accounts;

    public BigDecimal balanceOf(String customerId) {
        return accounts.findById(customerId).map(Account::getBalance).orElseThrow();
    }
}
