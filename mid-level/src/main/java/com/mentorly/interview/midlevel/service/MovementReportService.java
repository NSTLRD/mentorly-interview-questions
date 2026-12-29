package com.mentorly.interview.midlevel.service;

import java.util.List;

import com.mentorly.interview.midlevel.dto.AccountSummary;
import com.mentorly.interview.midlevel.entity.Account;
import com.mentorly.interview.midlevel.repository.AccountRepository;
import com.mentorly.interview.midlevel.repository.EagerAccountRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Question 4: the same report, with 1 query or with N+1. */
@Service
@Transactional(readOnly = true)
public class MovementReportService {

    private final AccountRepository accounts;
    private final EagerAccountRepository eagerAccounts;

    public MovementReportService(AccountRepository accounts, EagerAccountRepository eagerAccounts) {
        this.accounts = accounts;
        this.eagerAccounts = eagerAccounts;
    }

    /** Weak: one query for the accounts, and one more for each account. */
    public long countOneByOne() {
        return total(accounts.findAll());
    }

    /** Weak: EAGER runs the same queries, only earlier. */
    public long countWithEager() {
        return eagerAccounts.findAll().stream().mapToLong(account -> account.getMovements().size()).sum();
    }

    /** Strong, when you need the movements: one query with a join. */
    public long countWithJoinFetch() {
        return total(accounts.findAllWithMovements());
    }

    /** Strong, when you only need the number: the database counts. */
    public List<AccountSummary> summarize() {
        return accounts.summarize();
    }

    /** One page of accounts. With default_batch_fetch_size, their movements arrive in one extra query. */
    public long countPage(Pageable page) {
        return total(accounts.findAll(page).getContent());
    }

    private long total(List<Account> found) {
        return found.stream().mapToLong(account -> account.getMovements().size()).sum();
    }
}
