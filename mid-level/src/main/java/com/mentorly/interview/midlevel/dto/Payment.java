package com.mentorly.interview.midlevel.dto;

import java.math.BigDecimal;

public record Payment(String from, String to, BigDecimal amount) {
}
