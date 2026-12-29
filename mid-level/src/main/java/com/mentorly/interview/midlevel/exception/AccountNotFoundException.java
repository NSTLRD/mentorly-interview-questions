package com.mentorly.interview.midlevel.exception;

/** Unchecked: Spring rolls back by default. */
public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(String customerId) {
        super("Account not found: " + customerId);
    }
}
