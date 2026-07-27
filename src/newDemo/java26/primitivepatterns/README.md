# JEP 530: Primitive Types in Patterns, instanceof, and switch

What this demo shows:

- primitive `switch`;
- `NaN` handling;
- exact `int` match;
- exact `long` match;
- fractional `double` fallback;
- boxed object switch as a secondary example.

Main message:

Primitive patterns continue the pattern matching story from Java 16, 17, and 21.

Files:

- `Java26PrimitivePatternsDemo.java` - presentation scenario.
- `MeasurementClassifier.java` - primitive switch example.
- `ValueClassifier.java` - boxed object switch example.
