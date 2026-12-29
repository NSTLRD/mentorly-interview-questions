package com.mentorly.interview.senior.service;

import java.math.BigDecimal;

import com.mentorly.interview.senior.client.ExchangeRateClient;
import com.mentorly.interview.senior.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Question 3, weak: it keeps a database connection while it waits for the internet. */
@Service
public class ConnectionHoldingQuoteService {

    private final AccountRepository accounts;
    private final ExchangeRateClient rates;

    public ConnectionHoldingQuoteService(AccountRepository accounts, ExchangeRateClient rates) {
        this.accounts = accounts;
        this.rates = rates;
    }

    @Transactional(readOnly = true)
    public BigDecimal balanceInEuros(String customerId) {
        BigDecimal balance = accounts.findById(customerId).orElseThrow().getBalance();
        return balance.multiply(rates.dollarsToEuros());
    }
}
