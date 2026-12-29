package com.mentorly.interview.senior.client;

/** Question 4: Kafka, RabbitMQ or any other broker. Here it is an interface, so a test can break it. */
public interface EventBroker {

    void send(long eventId, String payload);
}
