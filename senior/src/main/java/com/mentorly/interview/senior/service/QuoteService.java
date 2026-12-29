package com.mentorly.interview.senior.service;

import java.math.BigDecimal;

import com.mentorly.interview.senior.client.ExchangeRateClient;
import com.mentorly.interview.senior.repository.AccountRepository;
import org.springframework.stereotype.Service;

/** Question 3, strong: the query returns its connection before the remote call starts. */
@Service
public class QuoteService {

    private final AccountRepository accounts;
    private final ExchangeRateClient rates;

    public QuoteService(AccountRepository accounts, ExchangeRateClient rates) {
        this.accounts = accounts;
        this.rates = rates;
    }

    public BigDecimal balanceInEuros(String customerId) {
        BigDecimal balance = accounts.findById(customerId).orElseThrow().getBalance();
        return balance.multiply(rates.dollarsToEuros());
    }
}
