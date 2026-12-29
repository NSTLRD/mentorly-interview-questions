package com.mentorly.interview.midlevel.exception;

/** Checked: Spring commits by default. */
public class AuditException extends Exception {

    public AuditException(String message) {
        super(message);
    }
}
