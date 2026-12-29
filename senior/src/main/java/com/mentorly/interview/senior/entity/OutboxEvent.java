package com.mentorly.interview.senior.entity;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

/** Question 4, strong: the event is a row, so it is saved in the same transaction as the order. */
@Entity
public class OutboxEvent {

    @Id
    @GeneratedValue
    private Long id;

    private String payload;

    private Instant publishedAt;

    protected OutboxEvent() {
    }

    public OutboxEvent(String payload) {
        this.payload = payload;
    }

    public void markPublished() {
        publishedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public String getPayload() {
        return payload;
    }
}
