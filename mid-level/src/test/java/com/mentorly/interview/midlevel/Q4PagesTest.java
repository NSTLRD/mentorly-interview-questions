package com.mentorly.interview.midlevel;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.IntStream;

import com.mentorly.interview.midlevel.repository.AccountRepository;
import com.mentorly.interview.midlevel.service.MovementReportService;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

/** 30 accounts with 3 movements each, and pages of 10 accounts. */
@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:batch-fetch",
        "spring.jpa.properties.hibernate.default_batch_fetch_size=50"
})
class Q4PagesTest {

    @Autowired AccountRepository accounts;
    @Autowired MovementReportService report;
    @Autowired EntityManagerFactory entityManagerFactory;
    Statistics statistics;

    @BeforeEach
    void setUp() {
        if (accounts.count() == 0) {
            accounts.saveAll(IntStream.rangeClosed(1, 30).mapToObj(Q4NPlusOneTest::accountWithMovements).toList());
        }
        statistics = entityManagerFactory.unwrap(SessionFactory.class).getStatistics();
        statistics.clear();
    }

    @Test
    void aJoinFetchLoadsOnlyThePageSinceHibernate74() {
        assertThat(accounts.findPageWithMovements(PageRequest.of(0, 10))).hasSize(10);

        assertThat(statistics.getEntityStatistics("com.mentorly.interview.midlevel.entity.Account").getLoadCount())
                .isEqualTo(10);
        assertThat(statistics.getPrepareStatementCount()).isEqualTo(1);
    }

    @Test
    void batchFetchingLoadsOnlyThePage() {
        assertThat(report.countPage(PageRequest.of(0, 10, Sort.by("customerId")))).isEqualTo(30);

        // The page, the total number of accounts, and all the movements of the page
        assertThat(statistics.getPrepareStatementCount()).isEqualTo(3);
        assertThat(statistics.getEntityStatistics("com.mentorly.interview.midlevel.entity.Account").getLoadCount())
                .isEqualTo(10);
    }
}
