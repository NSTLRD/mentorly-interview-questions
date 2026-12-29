# The answer never arrives, so the client sends the transfer again. How do you charge once?

## Weak answer

The account has a version field, so the second request fails. (The retry reads the new version, and it passes.)

## Strong answer

I insert an idempotency key and move the money in one transaction. A unique constraint rejects the second one, and I return the first receipt. The version field stays, but for another problem: two different transfers at the same time.

## Follow-up

Two retries arrive in the same millisecond. Is it enough to check if the key exists?

## Run it

- [VersionOnlyTransferService](../src/main/java/com/mentorly/interview/senior/service/VersionOnlyTransferService.java)
- [CheckFirstTransferService](../src/main/java/com/mentorly/interview/senior/service/CheckFirstTransferService.java)
- [IdempotentTransferService](../src/main/java/com/mentorly/interview/senior/service/IdempotentTransferService.java)
- [TransferExecutor](../src/main/java/com/mentorly/interview/senior/service/TransferExecutor.java)
- Test: [Q1DuplicateTransferTest](../src/test/java/com/mentorly/interview/senior/Q1DuplicateTransferTest.java)

```bash
mvn -pl senior test -Dtest=Q1DuplicateTransferTest
```

## Good to know

**What it costs:** you store the keys, and you decide when they expire.
