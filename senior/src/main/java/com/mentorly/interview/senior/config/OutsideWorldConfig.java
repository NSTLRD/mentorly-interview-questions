package com.mentorly.interview.senior.config;

import java.math.BigDecimal;

import com.mentorly.interview.senior.client.EventBroker;
import com.mentorly.interview.senior.client.ExchangeRateClient;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Stand-ins for the outside world, so the project runs without installing anything. */
@Configuration
public class OutsideWorldConfig {

    @Bean
    ExchangeRateClient exchangeRateClient() {
        return () -> new BigDecimal("0.90");
    }

    @Bean
    EventBroker eventBroker() {
        return (eventId, payload) -> LoggerFactory.getLogger(EventBroker.class).info("Event {}: {}", eventId, payload);
    }
}
