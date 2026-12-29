# You save an order and publish an event. Where can it break?

## Weak answer

I use an outbox, so every event arrives exactly once.

## Strong answer

The outbox saves the order and the event in the same transaction, and a relay publishes it later. It gives me at least once, not exactly once: the relay can stop after it sends and before it marks the event. So the consumer saves the event id, and ignores a repeated one.

## Follow-up

The relay sends the event, and it stops before it marks it as published. What happens when it comes back?

## Run it

- [SaveThenSendOrderService](../src/main/java/com/mentorly/interview/senior/service/SaveThenSendOrderService.java)
- [OutboxOrderService](../src/main/java/com/mentorly/interview/senior/service/OutboxOrderService.java)
- [OutboxRelay](../src/main/java/com/mentorly/interview/senior/service/OutboxRelay.java)
- [EmailConsumer](../src/main/java/com/mentorly/interview/senior/service/EmailConsumer.java)
- Test: [Q4OutboxTest](../src/test/java/com/mentorly/interview/senior/Q4OutboxTest.java)

```bash
mvn -pl senior test -Dtest=Q4OutboxTest
```

## Good to know

**What it costs:** a table to clean, a small delay, and one more process to watch.
