# Senior questions

| | Question | Test |
|---|---|---|
| 1 | [The answer never arrives, so the client sends the transfer again. How do you charge once?](questions/1-duplicate-transfer.md) | `Q1DuplicateTransferTest` |
| 2 | [The service is slow under load. Do we turn on virtual threads?](questions/2-virtual-threads.md) | `Q2VirtualThreadsTest` |
| 3 | [One endpoint went from 100 milliseconds to 5 seconds. What do you do first?](questions/3-slow-endpoint.md) | `Q3SlowEndpointTest` |
| 4 | [You save an order and publish an event. Where can it break?](questions/4-outbox.md) | `Q4OutboxTest` |
| 5 | [A new product. Monolith or microservices?](questions/5-monolith-or-microservices.md) | `Q5ModuleBoundariesTest` |

From the root of the repository:

```bash
mvn -pl senior test
```

The virtual threads demo runs without Maven:

```bash
java senior/benchmarks/VirtualThreadsDemo.java
```
