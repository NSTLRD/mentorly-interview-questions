package com.mentorly.interview.senior.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Question 4, strong: the same event can arrive twice, so the consumer remembers the ids. */
public class EmailConsumer {

    // In memory for the example. In a real app this is a table with a unique constraint.
    private final Set<Long> handled = new HashSet<>();
    private final List<String> sentEmails = new ArrayList<>();

    public void receive(long eventId, String payload) {
        if (!handled.add(eventId)) {
            return;
        }
        sentEmails.add(payload);
    }

    public List<String> sentEmails() {
        return List.copyOf(sentEmails);
    }
}
