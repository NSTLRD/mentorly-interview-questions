package com.mentorly.interview.senior.service;

import com.mentorly.interview.senior.dto.TransferRequest;
import com.mentorly.interview.senior.entity.UnprotectedReceipt;
import com.mentorly.interview.senior.repository.AccountRepository;
import com.mentorly.interview.senior.repository.UnprotectedReceiptRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Question 1, weak: two retries at the same time can both read "false" before one of them saves. */
@Service
public class CheckFirstTransferService {

    private final AccountRepository accounts;
    private final UnprotectedReceiptRepository receipts;

    public CheckFirstTransferService(AccountRepository accounts, UnprotectedReceiptRepository receipts) {
        this.accounts = accounts;
        this.receipts = receipts;
    }

    @Transactional
    public void transfer(String key, TransferRequest request) {
        if (receipts.existsByIdempotencyKey(key)) {
            return;
        }
        accounts.changeBalance(request.from(), request.amount().negate());
        accounts.changeBalance(request.to(), request.amount());
        receipts.save(new UnprotectedReceipt(key));
    }
}
