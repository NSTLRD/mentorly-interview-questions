package com.mentorly.interview.midlevel.service;

import com.mentorly.interview.midlevel.dto.Payment;
import com.mentorly.interview.midlevel.exception.AuditException;
import org.springframework.stereotype.Component;

@Component
public class AuditLog {

    public void record(Payment payment) throws AuditException {
        // A real one writes to a file or calls another system, and that can fail
    }
}
