# Live coding: make these nested ifs easier to read.

## Weak answer

Guard clauses, but with `<=` in the last check. The exact balance is now rejected, and nobody notices.

## Strong answer

First, I test the old version, with the limits: zero, the exact balance, no account. Then I refactor to guard clauses. If the tests are still green, I am done.

## Follow-up

Ana has 100 dollars, and she sends 100. What does your version do?

## Run it

- [NestedTransferCheck](../src/main/java/com/mentorly/interview/midlevel/service/NestedTransferCheck.java)
- [FirstTryTransferCheck](../src/main/java/com/mentorly/interview/midlevel/service/FirstTryTransferCheck.java)
- [GuardClauseTransferCheck](../src/main/java/com/mentorly/interview/midlevel/service/GuardClauseTransferCheck.java)
- Test: [Q5NestedIfsTest](../src/test/java/com/mentorly/interview/midlevel/Q5NestedIfsTest.java)

```bash
mvn -pl mid-level test -Dtest=Q5NestedIfsTest
```
