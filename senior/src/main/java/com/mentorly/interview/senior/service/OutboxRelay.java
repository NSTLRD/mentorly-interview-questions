package com.mentorly.interview.senior.service;

import com.mentorly.interview.senior.client.EventBroker;
import com.mentorly.interview.senior.entity.OutboxEvent;
import com.mentorly.interview.senior.repository.OutboxEventRepository;
import org.springframework.stereotype.Service;

/**
 * Question 4, strong. In a real app a scheduled job calls this every second.
 * With several copies of the app, only one may take each row: use a lock such as FOR UPDATE SKIP LOCKED.
 */
@Service
public class OutboxRelay {

    private final OutboxEventRepository outbox;
    private final EventBroker broker;

    public OutboxRelay(OutboxEventRepository outbox, EventBroker broker) {
        this.outbox = outbox;
        this.broker = broker;
    }

    public void publishPending() {
        outbox.findTop50ByPublishedAtIsNullOrderById().forEach(this::publish);
    }

    private void publish(OutboxEvent event) {
        broker.send(event.getId(), event.getPayload());
        // A crash right here sends the event again after the restart
        event.markPublished();
        outbox.save(event);
    }
}
