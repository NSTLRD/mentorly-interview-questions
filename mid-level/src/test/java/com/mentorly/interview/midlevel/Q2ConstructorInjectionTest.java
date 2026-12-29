package com.mentorly.interview.midlevel;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import com.mentorly.interview.midlevel.entity.Account;
import com.mentorly.interview.midlevel.repository.AccountRepository;
import com.mentorly.interview.midlevel.service.BalanceService;
import com.mentorly.interview.midlevel.service.FieldInjectedBalanceService;
import org.junit.jupiter.api.Test;

/** No Spring here on purpose. */
class Q2ConstructorInjectionTest {

    @Test
    void fieldInjectionLetsYouCreateABrokenObject() {
        var service = new FieldInjectedBalanceService();

        assertThatNullPointerException().isThrownBy(() -> service.balanceOf("ana"));
    }

    @Test
    void constructorInjectionNeedsNoSpringInTheTest() {
        AccountRepository accounts = mock(AccountRepository.class);
        when(accounts.findById("ana")).thenReturn(Optional.of(new Account("ana", new BigDecimal("1250.00"))));

        var service = new BalanceService(accounts);

        assertThat(service.balanceOf("ana")).isEqualByComparingTo("1250.00");
    }
}
