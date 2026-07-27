# Java 21: record patterns

What this demo shows:

- old `instanceof` pattern and manual accessor calls;
- record pattern in `instanceof`;
- nested record patterns;
- record patterns in `switch`.

Main message:

Records describe data shape. Record patterns let Java match and unpack that
shape directly.

Files:

- `Java21RecordPatternsDemo.java` - presentation scenario.
- `Point.java`, `Address.java`, `User.java` - record data model.
- `UserCreated.java`, `UserDeleted.java` - event records.
- `EventFormatter.java` - record patterns in switch.
