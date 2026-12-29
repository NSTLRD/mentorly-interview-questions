package com.mentorly.interview.senior.repository;

import com.mentorly.interview.senior.entity.UnprotectedReceipt;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UnprotectedReceiptRepository extends JpaRepository<UnprotectedReceipt, Long> {

    boolean existsByIdempotencyKey(String idempotencyKey);
}
