package com.mentorly.interview.midlevel;

import static com.mentorly.interview.midlevel.model.TransferDecision.APPROVED;
import static com.mentorly.interview.midlevel.model.TransferDecision.INSUFFICIENT_FUNDS;
import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.stream.Stream;

import com.mentorly.interview.midlevel.entity.Account;
import com.mentorly.interview.midlevel.service.FirstTryTransferCheck;
import com.mentorly.interview.midlevel.service.GuardClauseTransferCheck;
import com.mentorly.interview.midlevel.service.NestedTransferCheck;
import com.mentorly.interview.midlevel.service.TransferCheck;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class Q5NestedIfsTest {

    private static final Account ANA = new Account("ana", new BigDecimal("100"));

    private final TransferCheck nested = new NestedTransferCheck();
    private final TransferCheck guardClauses = new GuardClauseTransferCheck();
    private final TransferCheck firstTry = new FirstTryTransferCheck();

    static Stream<Arguments> transfers() {
        return Stream.of(
                Arguments.of("less than the balance", ANA, new BigDecimal("99")),
                Arguments.of("the whole balance", ANA, new BigDecimal("100")),
                Arguments.of("more than the balance", ANA, new BigDecimal("101")),
                Arguments.of("zero", ANA, BigDecimal.ZERO),
                Arguments.of("a negative amount", ANA, new BigDecimal("-1")),
                Arguments.of("no amount", ANA, null),
                Arguments.of("no account", null, new BigDecimal("10")));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("transfers")
    void theRefactoredVersionAnswersTheSame(String name, Account from, BigDecimal amount) {
        assertThat(guardClauses.check(from, amount)).isEqualTo(nested.check(from, amount));
    }

    @Test
    void theFirstTryRejectsTheWholeBalance() {
        BigDecimal wholeBalance = new BigDecimal("100");

        assertThat(nested.check(ANA, wholeBalance)).isEqualTo(APPROVED);
        assertThat(firstTry.check(ANA, wholeBalance)).isEqualTo(INSUFFICIENT_FUNDS);
    }
}
