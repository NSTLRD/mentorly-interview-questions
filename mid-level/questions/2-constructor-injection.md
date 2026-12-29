# Field injection or constructor injection? Why?

## Weak answer

The constructor, because field injection is deprecated. (It is not. It still works.)

## Strong answer

The constructor. With a constructor, the object is complete, or it does not exist. The fields can be final, and I can test it without Spring. If the constructor needs nine parameters, I can see that the class does too much. The Spring team recommends it, but field injection is not deprecated.

## Follow-up

Create both services with `new`, without Spring. What happens?

## Run it

- [FieldInjectedBalanceService](../src/main/java/com/mentorly/interview/midlevel/service/FieldInjectedBalanceService.java)
- [BalanceService](../src/main/java/com/mentorly/interview/midlevel/service/BalanceService.java)
- Test: [Q2ConstructorInjectionTest](../src/test/java/com/mentorly/interview/midlevel/Q2ConstructorInjectionTest.java)

```bash
mvn -pl mid-level test -Dtest=Q2ConstructorInjectionTest
```
