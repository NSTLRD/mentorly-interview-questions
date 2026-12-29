package com.mentorly.interview.midlevel.repository;

import java.util.List;

import com.mentorly.interview.midlevel.dto.AccountSummary;
import com.mentorly.interview.midlevel.entity.Account;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AccountRepository extends JpaRepository<Account, String> {

    @Query("select a from Account a left join fetch a.movements")
    List<Account> findAllWithMovements();

    /** Since Hibernate 7.4 the page is cut in SQL. Older versions read every row and cut it in memory. */
    @Query("select a from Account a left join fetch a.movements order by a.customerId")
    List<Account> findPageWithMovements(Pageable page);

    @Query("""
            select new com.mentorly.interview.midlevel.dto.AccountSummary(a.customerId, count(m))
            from Account a left join a.movements m
            group by a.customerId
            order by a.customerId
            """)
    List<AccountSummary> summarize();
}
