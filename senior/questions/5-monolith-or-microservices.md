# A new product. Monolith or microservices?

## Weak answer

Microservices, because they scale. (No question about the team, and no cost.)

## Strong answer

It depends on the team, so I ask first: how many developers, and does any part need to scale or to be released on its own? For six developers and no such part, a monolith with clear modules, and a test that breaks the build when a module uses the internals of another one.

## Follow-up

What would change your mind? Two teams that block each other, or one part that needs its own machines. Then I take out that module, not all of them.

## Run it

- [modules](../src/main/java/com/mentorly/interview/senior/modules)
- Test: [Q5ModuleBoundariesTest](../src/test/java/com/mentorly/interview/senior/Q5ModuleBoundariesTest.java)

```bash
mvn -pl senior test -Dtest=Q5ModuleBoundariesTest
```

## Good to know

**What it costs:** one bad deploy can stop everything. There is no single right answer: "microservices", with good reasons for this team, is a strong answer too.
