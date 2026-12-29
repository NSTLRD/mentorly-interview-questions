# Mid-level questions

| | Question | Test |
|---|---|---|
| 1 | [What happens if you change a key after you put it in a HashMap?](questions/1-hashmap-key.md) | `Q1HashMapKeyTest` |
| 2 | [Field injection or constructor injection? Why?](questions/2-constructor-injection.md) | `Q2ConstructorInjectionTest` |
| 3 | [A transactional payment fails in the middle. Does Ana get her money back?](questions/3-transactional.md) | `Q3TransactionalTest` |
| 4 | [Five accounts, six queries. What is wrong, and how do you fix it?](questions/4-n-plus-one.md) | `Q4NPlusOneTest` |
| 5 | [Live coding: make these nested ifs easier to read.](questions/5-nested-ifs.md) | `Q5NestedIfsTest` |

From the root of the repository:

```bash
mvn -pl mid-level test
```
