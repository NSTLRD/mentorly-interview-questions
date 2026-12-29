package com.mentorly.interview.senior.service;

import com.mentorly.interview.senior.dto.TransferRequest;
import com.mentorly.interview.senior.entity.TransferReceipt;
import com.mentorly.interview.senior.repository.AccountRepository;
import com.mentorly.interview.senior.repository.TransferReceiptRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/** The key and the money live in one transaction: both are saved, or none. */
@Component
public class TransferExecutor {

    private final AccountRepository accounts;
    private final TransferReceiptRepository receipts;

    public TransferExecutor(AccountRepository accounts, TransferReceiptRepository receipts) {
        this.accounts = accounts;
        this.receipts = receipts;
    }

    @Transactional
    public TransferReceipt execute(String key, TransferRequest request) {
        TransferReceipt receipt = receipts.saveAndFlush(new TransferReceipt(key, request));
        accounts.findById(request.from()).orElseThrow().withdraw(request.amount());
        accounts.findById(request.to()).orElseThrow().deposit(request.amount());
        return receipt;
    }
}
