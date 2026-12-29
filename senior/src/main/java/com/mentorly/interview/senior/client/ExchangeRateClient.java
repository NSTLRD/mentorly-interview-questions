package com.mentorly.interview.senior.client;

import java.math.BigDecimal;

/** Question 3: a provider on the internet. One day it answers in 20 ms, another day in 1 second. */
public interface ExchangeRateClient {

    BigDecimal dollarsToEuros();
}
