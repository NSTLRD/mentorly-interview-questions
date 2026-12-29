package com.mentorly.interview.senior.service;

import com.mentorly.interview.senior.dto.TransferRequest;
import com.mentorly.interview.senior.entity.TransferReceipt;
import com.mentorly.interview.senior.exception.IdempotencyKeyReusedException;
import com.mentorly.interview.senior.repository.TransferReceiptRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

/** Question 1, strong: a retry gets the first receipt back, and the money moves once. */
@Service
public class IdempotentTransferService {

    private final TransferExecutor executor;
    private final TransferReceiptRepository receipts;

    public IdempotentTransferService(TransferExecutor executor, TransferReceiptRepository receipts) {
        this.executor = executor;
        this.receipts = receipts;
    }

    public TransferReceipt transfer(String key, TransferRequest request) {
        try {
            return executor.execute(key, request);
        } catch (DataIntegrityViolationException duplicate) {
            return firstReceipt(key, request);
        }
    }

    private TransferReceipt firstReceipt(String key, TransferRequest request) {
        TransferReceipt receipt = receipts.findByIdempotencyKey(key).orElseThrow();
        if (!receipt.isFor(request)) {
            throw new IdempotencyKeyReusedException(key);
        }
        return receipt;
    }
}
