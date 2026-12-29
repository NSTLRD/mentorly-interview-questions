package com.mentorly.interview.senior;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import com.mentorly.interview.senior.client.ExchangeRateClient;
import com.mentorly.interview.senior.entity.Account;
import com.mentorly.interview.senior.repository.AccountRepository;
import com.mentorly.interview.senior.service.ConnectionHoldingQuoteService;
import com.mentorly.interview.senior.service.QuoteService;
import com.zaxxer.hikari.HikariDataSource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

/** 50 requests at the same time, and the default pool of 10 connections. */
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:quotes")
class Q3SlowEndpointTest {

    private static volatile Duration providerDelay = Duration.ZERO;

    @TestConfiguration
    static class SlowProvider {
        @Bean
        @Primary
        ExchangeRateClient slowRates() {
            return () -> {
                sleep(providerDelay);
                return new BigDecimal("0.90");
            };
        }
    }

    @Autowired AccountRepository accounts;
    @Autowired ConnectionHoldingQuoteService holding;
    @Autowired QuoteService releasing;
    @Autowired HikariDataSource dataSource;

    @BeforeEach
    void setUp() {
        if (accounts.count() == 0) {
            accounts.save(new Account("ana", new BigDecimal("1250")));
        }
        providerDelay = Duration.ZERO;
        slowest(() -> releasing.balanceInEuros("ana")); // warm up
    }

    @Test
    void aSlowProviderEmptiesTheConnectionPool() {
        providerDelay = Duration.ofMillis(20);
        long before = slowest(() -> holding.balanceInEuros("ana"));

        providerDelay = Duration.ofSeconds(1);
        long during = slowest(() -> holding.balanceInEuros("ana"));
        long fixed = slowest(() -> releasing.balanceInEuros("ana"));

        System.out.printf("%nprovider 20 ms, connection held:     slowest request %,5d ms%n", before);
        System.out.printf("provider 1 s,   connection held:     slowest request %,5d ms%n", during);
        System.out.printf("provider 1 s,   connection released: slowest request %,5d ms%n%n", fixed);
        assertThat(during).isGreaterThanOrEqualTo(5_000);
        assertThat(fixed).isLessThan(during / 2);
    }

    @Test
    void fortyRequestsWaitForAConnection() {
        providerDelay = Duration.ofSeconds(1);
        var pool = dataSource.getHikariPoolMXBean();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 50; i++) {
                executor.submit(() -> holding.balanceInEuros("ana"));
            }
            sleep(Duration.ofMillis(500));

            System.out.printf("%nhikaricp.connections.active  = %d%n", pool.getActiveConnections());
            System.out.printf("hikaricp.connections.pending = %d%n%n", pool.getThreadsAwaitingConnection());
            assertThat(pool.getActiveConnections()).isEqualTo(10);
            assertThat(pool.getThreadsAwaitingConnection()).isEqualTo(40);
        }
    }

    private static long slowest(Callable<BigDecimal> request) {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<Long>> times = new ArrayList<>();
            for (int i = 0; i < 50; i++) {
                times.add(executor.submit(() -> {
                    long start = System.nanoTime();
                    request.call();
                    return Duration.ofNanos(System.nanoTime() - start).toMillis();
                }));
            }
            return times.stream().mapToLong(Q3SlowEndpointTest::value).max().orElseThrow();
        }
    }

    private static long value(Future<Long> time) {
        try {
            return time.get();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private static void sleep(Duration time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
