package com.mentorly.interview.senior.repository;

import java.math.BigDecimal;

import com.mentorly.interview.senior.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface AccountRepository extends JpaRepository<Account, String> {

    @Modifying
    @Query("update Account a set a.balance = a.balance + :change where a.customerId = :customerId")
    void changeBalance(String customerId, BigDecimal change);
}
