# JEP 500: Prepare to Make Final Mean Final

What this demo shows:

- object with a `private final` field;
- deep reflection mutation;
- Java 26 warning by default;
- strict mode with `--illegal-final-field-mutation=deny`.

Main message:

Java wants final fields to mean what developers already think they mean.

Files:

- `Java26FinalMeansFinalDemo.java` - presentation scenario.
- `User.java` - immutable-looking model.
- `FinalFieldMutator.java` - reflection helper used only for the demo.

Strict mode:

```bash
jenv exec java --enable-preview --illegal-final-field-mutation=deny -cp /tmp/newdemo-java26-classes newDemo.java26.finalfields.Java26FinalMeansFinalDemo
```
