# Mentorly interview questions

Java interview questions with a weak answer, a strong answer, and code that proves it.
They come from the mock interviews of the Mentorly channel. The interviews are simulations with a script.
The code is real: every answer has a test.

## Mid-level

| | Question | Test |
|---|---|---|
| 1 | [What happens if you change a key after you put it in a HashMap?](mid-level/questions/1-hashmap-key.md) | `Q1HashMapKeyTest` |
| 2 | [Field injection or constructor injection? Why?](mid-level/questions/2-constructor-injection.md) | `Q2ConstructorInjectionTest` |
| 3 | [A transactional payment fails in the middle. Does Ana get her money back?](mid-level/questions/3-transactional.md) | `Q3TransactionalTest` |
| 4 | [Five accounts, six queries. What is wrong, and how do you fix it?](mid-level/questions/4-n-plus-one.md) | `Q4NPlusOneTest` |
| 5 | [Live coding: make these nested ifs easier to read.](mid-level/questions/5-nested-ifs.md) | `Q5NestedIfsTest` |

## Senior

| | Question | Test |
|---|---|---|
| 1 | [The answer never arrives, so the client sends the transfer again. How do you charge once?](senior/questions/1-duplicate-transfer.md) | `Q1DuplicateTransferTest` |
| 2 | [The service is slow under load. Do we turn on virtual threads?](senior/questions/2-virtual-threads.md) | `Q2VirtualThreadsTest` |
| 3 | [One endpoint went from 100 milliseconds to 5 seconds. What do you do first?](senior/questions/3-slow-endpoint.md) | `Q3SlowEndpointTest` |
| 4 | [You save an order and publish an event. Where can it break?](senior/questions/4-outbox.md) | `Q4OutboxTest` |
| 5 | [A new product. Monolith or microservices?](senior/questions/5-monolith-or-microservices.md) | `Q5ModuleBoundariesTest` |

## Run the tests

You need Java 25 and Maven. The database is H2, in memory, so there is nothing to install.

```bash
mvn test
```

41 tests: 24 for mid-level and 17 for senior. Some of them prove that the weak answer fails.

## How it is organized

```
mentorly-interview-questions
├── mid-level
│   ├── questions      one page per question
│   └── src            model, entity, repository, dto, service, exception
└── senior
    ├── questions
    ├── benchmarks     VirtualThreadsDemo, to run with two versions of Java
    └── src            the same layers, plus client, config and modules
```

A class with a weak answer says so in its name or in its comment. Please don't copy that one.
