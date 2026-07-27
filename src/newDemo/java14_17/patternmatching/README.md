# Java 16: pattern matching for instanceof

What this demo shows:

- old `instanceof` check plus manual cast;
- pattern variable in `instanceof`;
- flow scoping;
- use with normal domain objects.

Main message:

Pattern matching reduces the distance between checking a value and using it.
Instead of checking type and casting manually, Java lets us bind the checked
value directly.

Files:

- `Java16PatternMatchingDemo.java` - presentation scenario.
- `PatternSamples.java` - sample values.
- `UserProfile.java` - small domain model.
