package com.mentorly.interview.midlevel;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.stream.IntStream;

import com.mentorly.interview.midlevel.entity.Account;
import com.mentorly.interview.midlevel.repository.AccountRepository;
import com.mentorly.interview.midlevel.service.MovementReportService;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/** 5 accounts with 3 movements each. */
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:n-plus-one")
class Q4NPlusOneTest {

    @Autowired AccountRepository accounts;
    @Autowired MovementReportService report;
    @Autowired EntityManagerFactory entityManagerFactory;
    Statistics statistics;

    @BeforeEach
    void setUp() {
        if (accounts.count() == 0) {
            accounts.saveAll(IntStream.rangeClosed(1, 5).mapToObj(Q4NPlusOneTest::accountWithMovements).toList());
        }
        statistics = entityManagerFactory.unwrap(SessionFactory.class).getStatistics();
        statistics.clear();
    }

    @Test
    void lazyMovementsRunSixQueries() {
        assertThat(report.countOneByOne()).isEqualTo(15);
        assertThat(statistics.getPrepareStatementCount()).isEqualTo(6);
    }

    @Test
    void eagerRunsSixQueriesToo() {
        assertThat(report.countWithEager()).isEqualTo(15);
        assertThat(statistics.getPrepareStatementCount()).isEqualTo(6);
    }

    @Test
    void joinFetchRunsOneQuery() {
        assertThat(report.countWithJoinFetch()).isEqualTo(15);
        assertThat(statistics.getPrepareStatementCount()).isEqualTo(1);
    }

    @Test
    void theDatabaseCanCountInOneQuery() {
        assertThat(report.summarize()).hasSize(5).allMatch(summary -> summary.movements() == 3);
        assertThat(statistics.getPrepareStatementCount()).isEqualTo(1);
    }

    static Account accountWithMovements(int number) {
        Account account = new Account("customer-" + number, new BigDecimal("100"));
        IntStream.rangeClosed(1, 3).forEach(i -> account.addMovement("Coffee " + i, new BigDecimal("-12.50")));
        return account;
    }
}
