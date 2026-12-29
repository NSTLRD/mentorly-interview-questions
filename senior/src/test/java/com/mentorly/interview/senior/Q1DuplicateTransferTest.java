package com.mentorly.interview.senior;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.mockito.AdditionalAnswers.delegatesTo;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import com.mentorly.interview.senior.dto.TransferRequest;
import com.mentorly.interview.senior.entity.Account;
import com.mentorly.interview.senior.entity.TransferReceipt;
import com.mentorly.interview.senior.exception.IdempotencyKeyReusedException;
import com.mentorly.interview.senior.repository.AccountRepository;
import com.mentorly.interview.senior.repository.UnprotectedReceiptRepository;
import com.mentorly.interview.senior.service.CheckFirstTransferService;
import com.mentorly.interview.senior.service.IdempotentTransferService;
import com.mentorly.interview.senior.service.VersionOnlyTransferService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.support.TransactionTemplate;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:transfers;LOCK_TIMEOUT=5000")
class Q1DuplicateTransferTest {

    private static final TransferRequest HUNDRED = new TransferRequest("ana", "luis", new BigDecimal("100"));

    @Autowired AccountRepository accounts;
    @Autowired VersionOnlyTransferService versionOnly;
    @Autowired CheckFirstTransferService checkFirst;
    @Autowired IdempotentTransferService idempotent;
    @Autowired UnprotectedReceiptRepository unprotectedReceipts;
    @Autowired TransactionTemplate transactions;

    private final String key = UUID.randomUUID().toString();

    @BeforeEach
    void setUp() {
        accounts.deleteAll();
        accounts.save(new Account("ana", new BigDecimal("1250")));
        accounts.save(new Account("luis", new BigDecimal("300")));
    }

    @Test
    void theVersionFieldDoesNotStopARetry() {
        versionOnly.transfer(HUNDRED);
        versionOnly.transfer(HUNDRED);

        assertThat(balanceOf("ana")).isEqualByComparingTo("1050");
    }

    @Test
    void checkingFirstStopsALateRetry() {
        checkFirst.transfer(key, HUNDRED);
        checkFirst.transfer(key, HUNDRED);

        assertThat(balanceOf("ana")).isEqualByComparingTo("1150");
    }

    @Test
    void checkingFirstFailsWhenTwoRetriesArriveTogether() throws Exception {
        CyclicBarrier bothHaveChecked = new CyclicBarrier(2);
        UnprotectedReceiptRepository pausedAfterTheCheck = mock(delegatesTo(unprotectedReceipts));
        doAnswer(call -> {
            boolean alreadyUsed = unprotectedReceipts.existsByIdempotencyKey(key);
            bothHaveChecked.await();
            return alreadyUsed;
        }).when(pausedAfterTheCheck).existsByIdempotencyKey(key);
        var service = new CheckFirstTransferService(accounts, pausedAfterTheCheck);

        twice(() -> transactions.executeWithoutResult(status -> service.transfer(key, HUNDRED)));

        assertThat(balanceOf("ana")).isEqualByComparingTo("1050");
    }

    @Test
    void theUniqueKeyChargesOnceWhenTwoRetriesArriveTogether() throws Exception {
        twice(() -> idempotent.transfer(key, HUNDRED));

        assertThat(balanceOf("ana")).isEqualByComparingTo("1150");
        assertThat(balanceOf("luis")).isEqualByComparingTo("400");
    }

    @Test
    void aRetryGetsTheFirstReceipt() {
        TransferReceipt first = idempotent.transfer(key, HUNDRED);
        TransferReceipt retry = idempotent.transfer(key, HUNDRED);

        assertThat(retry.getId()).isEqualTo(first.getId());
        assertThat(balanceOf("ana")).isEqualByComparingTo("1150");
    }

    @Test
    void theSameKeyWithAnotherAmountIsRejected() {
        idempotent.transfer(key, HUNDRED);
        var another = new TransferRequest("ana", "luis", new BigDecimal("900"));

        assertThatExceptionOfType(IdempotencyKeyReusedException.class)
                .isThrownBy(() -> idempotent.transfer(key, another));
        assertThat(balanceOf("ana")).isEqualByComparingTo("1150");
    }

    private void twice(Runnable transfer) throws Exception {
        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {
            Future<?> first = executor.submit(transfer);
            Future<?> second = executor.submit(transfer);
            first.get();
            second.get();
        }
    }

    private BigDecimal balanceOf(String customerId) {
        return accounts.findById(customerId).orElseThrow().getBalance();
    }
}
