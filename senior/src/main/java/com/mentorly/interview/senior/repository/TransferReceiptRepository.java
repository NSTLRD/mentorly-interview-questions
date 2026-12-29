package com.mentorly.interview.senior.repository;

import java.util.Optional;

import com.mentorly.interview.senior.entity.TransferReceipt;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferReceiptRepository extends JpaRepository<TransferReceipt, Long> {

    Optional<TransferReceipt> findByIdempotencyKey(String idempotencyKey);
}
