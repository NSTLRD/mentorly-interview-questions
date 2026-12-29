# A transactional payment fails in the middle. Does Ana get her money back?

## Weak answer

Yes. Any exception rolls everything back.

## Strong answer

By default, Spring rolls back for `RuntimeException` and `Error`. For a checked exception it commits, so I write the rule with `rollbackFor`. And the annotation works through a proxy: a call from another method of the same class never touches the proxy, so there is no transaction. I move the method to another bean.

## Follow-up

The error is a runtime exception now, but `payAll` calls `pay` in the same class. Does it roll back?

## Run it

- [DefaultRollbackPaymentService](../src/main/java/com/mentorly/interview/midlevel/service/DefaultRollbackPaymentService.java)
- [PaymentService](../src/main/java/com/mentorly/interview/midlevel/service/PaymentService.java)
- [SelfCallingPayrollService](../src/main/java/com/mentorly/interview/midlevel/service/SelfCallingPayrollService.java)
- [PayrollService](../src/main/java/com/mentorly/interview/midlevel/service/PayrollService.java)
- Test: [Q3TransactionalTest](../src/test/java/com/mentorly/interview/midlevel/Q3TransactionalTest.java)

```bash
mvn -pl mid-level test -Dtest=Q3TransactionalTest
```

## Good to know

Since Spring 6.2 you can change the default for the whole application with `@EnableTransactionManagement(rollbackOn = ALL_EXCEPTIONS)`.
