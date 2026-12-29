# Five accounts, six queries. What is wrong, and how do you fix it?

## Weak answer

It is the N+1 problem. I would change the relation from lazy to eager.

## Strong answer

Eager does not fix it: `findAll` still runs one query for each account, and every other screen pays for the movements too. If I need the movements, I use a join fetch. If I only need the number, the database counts.

## Follow-up

And with pages? Check the version. Before Hibernate 7.4, a join fetch with a page read every row into memory (warning HHH90003004). Since 7.4 the page is cut in SQL. `Q4PagesTest` shows it with the version of this project.

## Run it

- [MovementReportService](../src/main/java/com/mentorly/interview/midlevel/service/MovementReportService.java)
- [AccountRepository](../src/main/java/com/mentorly/interview/midlevel/repository/AccountRepository.java)
- Test: [Q4NPlusOneTest](../src/test/java/com/mentorly/interview/midlevel/Q4NPlusOneTest.java)

```bash
mvn -pl mid-level test -Dtest=Q4NPlusOneTest
```

## Good to know

The pages are in [Q4PagesTest](../src/test/java/com/mentorly/interview/midlevel/Q4PagesTest.java).
