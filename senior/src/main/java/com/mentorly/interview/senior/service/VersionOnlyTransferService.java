package com.mentorly.interview.senior.service;

import com.mentorly.interview.senior.dto.TransferRequest;
import com.mentorly.interview.senior.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Question 1, weak: @Version protects the balance, but it does not know that this is a retry. */
@Service
public class VersionOnlyTransferService {

    private final AccountRepository accounts;

    public VersionOnlyTransferService(AccountRepository accounts) {
        this.accounts = accounts;
    }

    @Transactional
    public void transfer(TransferRequest request) {
        accounts.findById(request.from()).orElseThrow().withdraw(request.amount());
        accounts.findById(request.to()).orElseThrow().deposit(request.amount());
    }
}
