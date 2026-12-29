# The service is slow under load. Do we turn on virtual threads?

## Weak answer

Yes, virtual threads are faster.

## Strong answer

They help when many requests wait at the same time. They do not make the CPU faster, and they do not give me more connections. I would measure first, and I would check our Java version.

## Follow-up

Do you replace every `synchronized` block with a `ReentrantLock`? That was good advice for Java 21. Since Java 24 (JEP 491), a virtual thread that waits inside `synchronized` lets the platform thread go. A few rare cases still pin, like native code.

## Run it

- [VirtualThreadsDemo](../benchmarks/VirtualThreadsDemo.java)
- Test: [Q2VirtualThreadsTest](../src/test/java/com/mentorly/interview/senior/Q2VirtualThreadsTest.java)

```bash
mvn -pl senior test -Dtest=Q2VirtualThreadsTest
```

## Good to know

Results on one laptop, 1,000 tasks that wait 100 ms. Yours will be different:

| | Java 21 | Java 25 |
|---|---|---|
| Pool of 100 threads | 1,078 ms | 1,109 ms |
| Virtual threads | 106 ms | 111 ms |
| Virtual threads, 10 connections | 10,496 ms | 10,395 ms |
| Virtual threads, inside `synchronized` | 9,525 ms | 107 ms |
