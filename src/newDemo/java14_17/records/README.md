# Java 16: records

What this demo shows:

- old immutable DTO boilerplate;
- record as a concise immutable data carrier;
- generated accessors, `equals`, `hashCode`, and `toString`;
- compact constructor validation;
- record as a map key.

Main message:

Records are great for DTOs, events, commands, API responses, and value-like
objects. They are not always a drop-in replacement for entities with identity
and lifecycle.

Files:

- `Java16RecordsDemo.java` - presentation scenario.
- `OldUserDto.java` - old boilerplate style.
- `UserDto.java` - record version.
- `Money.java` - record with compact constructor validation.
