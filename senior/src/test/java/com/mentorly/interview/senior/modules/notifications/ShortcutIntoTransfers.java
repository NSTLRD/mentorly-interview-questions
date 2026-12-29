package com.mentorly.interview.senior.modules.notifications;

import java.math.BigDecimal;

import com.mentorly.interview.senior.modules.transfers.internal.DailyLimit;

/** Wrong on purpose. The architecture test must catch it. */
public class ShortcutIntoTransfers {

    private final DailyLimit limit = new DailyLimit(BigDecimal.TEN);
}
