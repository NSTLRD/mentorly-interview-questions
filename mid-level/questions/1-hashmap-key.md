# What happens if you change a key after you put it in a HashMap?

## Weak answer

The map updates itself, because it is the same object.

## Strong answer

The map never notices. `hashCode` now points to another bucket, so `get` returns `null`, although the entry is still inside and `size()` is still 1. A key must not change. I would use a record: its fields are final, and Java writes `equals` and `hashCode` for me.

## Follow-up

And if you search with the old value? You reach the right bucket, but `equals` says no, because the key inside has the new value.

## Run it

- [MutableAccountKey](../src/main/java/com/mentorly/interview/midlevel/model/MutableAccountKey.java)
- [AccountKey](../src/main/java/com/mentorly/interview/midlevel/model/AccountKey.java)
- Test: [Q1HashMapKeyTest](../src/test/java/com/mentorly/interview/midlevel/Q1HashMapKeyTest.java)

```bash
mvn -pl mid-level test -Dtest=Q1HashMapKeyTest
```
