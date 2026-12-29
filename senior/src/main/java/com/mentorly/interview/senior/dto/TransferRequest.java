package com.mentorly.interview.senior.dto;

import java.math.BigDecimal;

public record TransferRequest(String from, String to, BigDecimal amount) {
}
