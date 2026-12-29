package com.mentorly.interview.midlevel;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;

import java.math.BigDecimal;
import java.util.List;

import com.mentorly.interview.midlevel.dto.Payment;
import com.mentorly.interview.midlevel.entity.Account;
import com.mentorly.interview.midlevel.exception.AccountNotFoundException;
import com.mentorly.interview.midlevel.exception.AuditException;
import com.mentorly.interview.midlevel.repository.AccountRepository;
import com.mentorly.interview.midlevel.service.AuditLog;
import com.mentorly.interview.midlevel.service.DefaultRollbackPaymentService;
import com.mentorly.interview.midlevel.service.PaymentService;
import com.mentorly.interview.midlevel.service.PayrollService;
import com.mentorly.interview.midlevel.service.SelfCallingPayrollService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
class Q3TransactionalTest {

    private static final Payment TO_LUIS = new Payment("ana", "luis", new BigDecimal("100"));
    private static final Payment TO_NOBODY = new Payment("ana", "nobody", new BigDecimal("100"));

    @Autowired AccountRepository accounts;
    @Autowired DefaultRollbackPaymentService defaultRollback;
    @Autowired PaymentService paymentService;
    @Autowired SelfCallingPayrollService selfCalling;
    @Autowired PayrollService payrollService;
    @MockitoBean AuditLog audit;

    @BeforeEach
    void setUp() {
        accounts.save(new Account("ana", new BigDecimal("1250")));
        accounts.save(new Account("luis", new BigDecimal("300")));
    }

    @Test
    void aCheckedExceptionCommitsHalfOfThePayment() throws Exception {
        doThrow(new AuditException("audit is down")).when(audit).record(any());

        assertThatExceptionOfType(AuditException.class).isThrownBy(() -> defaultRollback.pay(TO_LUIS));

        assertThat(balanceOf("ana")).isEqualByComparingTo("1150");
        assertThat(balanceOf("luis")).isEqualByComparingTo("300");
    }

    @Test
    void rollbackForUndoesTheWholePayment() throws Exception {
        doThrow(new AuditException("audit is down")).when(audit).record(any());

        assertThatExceptionOfType(AuditException.class).isThrownBy(() -> paymentService.pay(TO_LUIS));

        assertThat(balanceOf("ana")).isEqualByComparingTo("1250");
    }

    @Test
    void anUncheckedExceptionRollsBackByDefault() {
        assertThatExceptionOfType(AccountNotFoundException.class).isThrownBy(() -> selfCalling.pay(TO_NOBODY));

        assertThat(balanceOf("ana")).isEqualByComparingTo("1250");
    }

    @Test
    void callingItFromTheSameClassSkipsTheTransaction() {
        assertThatExceptionOfType(AccountNotFoundException.class)
                .isThrownBy(() -> selfCalling.payAll(List.of(TO_NOBODY)));

        assertThat(balanceOf("ana")).isEqualByComparingTo("1150");
    }

    @Test
    void callingItFromAnotherBeanUsesTheTransaction() {
        assertThatExceptionOfType(AccountNotFoundException.class)
                .isThrownBy(() -> payrollService.payAll(List.of(TO_NOBODY)));

        assertThat(balanceOf("ana")).isEqualByComparingTo("1250");
    }

    private BigDecimal balanceOf(String customerId) {
        return accounts.findById(customerId).orElseThrow().getBalance();
    }
}
