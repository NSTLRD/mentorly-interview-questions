package com.mentorly.interview.senior.exception;

/** The same key arrived with a different transfer. That is a bug in the client, not a retry. */
public class IdempotencyKeyReusedException extends RuntimeException {

    public IdempotencyKeyReusedException(String key) {
        super("Idempotency key already used for another transfer: " + key);
    }
}
