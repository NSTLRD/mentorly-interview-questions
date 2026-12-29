# One endpoint went from 100 milliseconds to 5 seconds. What do you do first?

## Weak answer

I would add a cache. Or make the pool bigger.

## Strong answer

In order. What changed, and who is affected? If there was a deploy, I roll back first, and I investigate later. Then the trace, then the pool, then the code. Here, a transactional method calls a slow provider, so every request keeps a connection while it waits. I move the call out of the transaction, and the provider gets a timeout.

## Follow-up

You make the pool bigger. What happens when the provider takes two seconds?

## Run it

- [ConnectionHoldingQuoteService](../src/main/java/com/mentorly/interview/senior/service/ConnectionHoldingQuoteService.java)
- [QuoteService](../src/main/java/com/mentorly/interview/senior/service/QuoteService.java)
- Test: [Q3SlowEndpointTest](../src/test/java/com/mentorly/interview/senior/Q3SlowEndpointTest.java)

```bash
mvn -pl senior test -Dtest=Q3SlowEndpointTest
```

## Good to know

**What it costs:** the rate can change between the call and the transaction, so decide how old a rate can be.
