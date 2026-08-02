# Java Evolution Presentation Demos

This project contains small Java demos for a presentation about the evolution of
Java from Java 8 to Java 26.

The main demo code is in [`src/newDemo`](src/newDemo). Each version group has its
own README, and each feature folder also has a README with a short explanation,
demo notes, and official documentation links.

## Main idea

The presentation is built as a story:

- Java started as a stable, portable, object-oriented platform.
- Java 8 introduced the first big wave of modern Java features.
- Later releases made Java more expressive, safer, and better for cloud/server
  workloads.
- Java 26 continues this direction with stronger integrity, better concurrency,
  HTTP/3 support, lazy constants, and pattern matching improvements.

Use the code examples as live demos during the presentation. The examples are
intentionally small, readable, and separated into demo classes, model classes,
and helper classes.

## Requirements

- JDK 26 installed.
- `jenv` configured with Java 26, or `JAVA_HOME` pointing to JDK 26.
- IntelliJ IDEA project SDK set to Java 26.
- Preview features enabled when compiling and running Java 26 / preview demos.

If you use IntelliJ IDEA:

- Project Structure -> Project SDK: Java 26.
- Language level: Java 26 with preview features.
- For manual run configurations, add VM option: `--enable-preview`.

## Compile all demos

From the project root:

```bash
jenv exec javac --release 26 --enable-preview -d /tmp/newdemo-all-classes $(find src/newDemo -name '*.java')
```

If you do not use `jenv`, run the same command with `javac` from JDK 26:

```bash
javac --release 26 --enable-preview -d /tmp/newdemo-all-classes $(find src/newDemo -name '*.java')
```

## Run examples

General format:

```bash
jenv exec java --enable-preview -cp /tmp/newdemo-all-classes fully.qualified.ClassName
```

Example:

```bash
jenv exec java --enable-preview -cp /tmp/newdemo-all-classes newDemo.java26.structuredconcurrency.Java26StructuredConcurrencyDemo
```

For older examples, `--enable-preview` is not logically required, but it is fine
to keep it when all examples were compiled together with preview enabled.

## Presentation navigation

### Java 8

Folder: [`src/newDemo/java8`](src/newDemo/java8)

Main story: Java becomes more functional and more convenient for data processing.

Examples:

- [`lambdas`](src/newDemo/java8/lambdas): lambdas and functional interfaces.
- [`streams`](src/newDemo/java8/streams): Stream API pipelines.
- [`optional`](src/newDemo/java8/optional): explicit absence with `Optional`.
- [`datetime`](src/newDemo/java8/datetime): modern Date/Time API.

Recommended first run:

```bash
jenv exec java --enable-preview -cp /tmp/newdemo-all-classes newDemo.java8.lambdas.Java8LambdasDemo
```

### Java 10/11

Folder: [`src/newDemo/java10_11`](src/newDemo/java10_11)

Main story: Java improves everyday developer experience and adds a modern HTTP
client.

Examples:

- [`var`](src/newDemo/java10_11/var): local-variable type inference.
- [`httpclient`](src/newDemo/java10_11/httpclient): Java 11 `HttpClient`.
- [`stringapi`](src/newDemo/java10_11/stringapi): useful Java 11 `String` APIs.
- [`singlefile`](src/newDemo/java10_11/singlefile): running a single source file.

Recommended first run:

```bash
jenv exec java --enable-preview -cp /tmp/newdemo-all-classes newDemo.java10_11.var.Java10VarDemo
```

Single-file demo can also be run directly:

```bash
jenv exec java src/newDemo/java10_11/singlefile/SingleFileDemo.java
```

### Java 14-17

Folder: [`src/newDemo/java14_17`](src/newDemo/java14_17)

Main story: Java becomes more expressive for domain modeling and decision logic.
Java 17 is an important LTS release.

Examples:

- [`switches`](src/newDemo/java14_17/switches): switch expressions.
- [`records`](src/newDemo/java14_17/records): records as compact data carriers.
- [`sealed`](src/newDemo/java14_17/sealed): sealed classes and controlled type hierarchies.
- [`patternmatching`](src/newDemo/java14_17/patternmatching): pattern matching for `instanceof`.

Recommended first run:

```bash
jenv exec java --enable-preview -cp /tmp/newdemo-all-classes newDemo.java14_17.switches.Java14SwitchExpressionsDemo
```

### Java 19-21

Folder: [`src/newDemo/java19_21`](src/newDemo/java19_21)

Main story: Java improves concurrency and matures pattern matching. Java 21 is
another major LTS release.

Examples:

- [`virtualthreads`](src/newDemo/java19_21/virtualthreads): virtual threads for blocking workloads.
- [`patternswitch`](src/newDemo/java19_21/patternswitch): pattern matching in switch.
- [`recordpatterns`](src/newDemo/java19_21/recordpatterns): destructuring records in patterns.
- [`sequencedcollections`](src/newDemo/java19_21/sequencedcollections): first/last/reversed operations for ordered collections.

Recommended first run:

```bash
jenv exec java --enable-preview -cp /tmp/newdemo-all-classes newDemo.java19_21.virtualthreads.Java21VirtualThreadsDemo
```

### Java 22-25

Folder: [`src/newDemo/java22_25`](src/newDemo/java22_25)

Main story: Java experiments with simpler source files, safer context passing,
native memory access, and stream extensibility.

Examples:

- [`unnamed`](src/newDemo/java22_25/unnamed): unnamed variables and patterns.
- [`compactsource`](src/newDemo/java22_25/compactsource): compact source-file style.
- [`scopedvalues`](src/newDemo/java22_25/scopedvalues): scoped values as a safer alternative to many `ThreadLocal` use cases.
- [`foreignmemory`](src/newDemo/java22_25/foreignmemory): Foreign Function and Memory API.
- [`streamgatherers`](src/newDemo/java22_25/streamgatherers): custom stream intermediate operations.

Recommended first run:

```bash
jenv exec java --enable-preview -cp /tmp/newdemo-all-classes newDemo.java22_25.unnamed.Java22UnnamedVariablesDemo
```

### Java 26

Folder: [`src/newDemo/java26`](src/newDemo/java26)

Main story: Java 26 focuses on stronger runtime integrity, structured
concurrency, better lazy initialization, HTTP/3, and more complete pattern
matching.

Examples:

- [`finalfields`](src/newDemo/java26/finalfields): preparing to make final fields truly final.
- [`structuredconcurrency`](src/newDemo/java26/structuredconcurrency): grouping related concurrent tasks.
- [`primitivepatterns`](src/newDemo/java26/primitivepatterns): primitive types in patterns, `instanceof`, and `switch`.
- [`http3`](src/newDemo/java26/http3): HTTP/3 support in the Java HTTP Client API.
- [`lazyconstants`](src/newDemo/java26/lazyconstants): explicit lazy initialization with `LazyConstant`.

Recommended first run:

```bash
jenv exec java --enable-preview -cp /tmp/newdemo-all-classes newDemo.java26.finalfields.Java26FinalMeansFinalDemo
```

Strict final-field mode demo:

```bash
jenv exec java --enable-preview --illegal-final-field-mutation=deny -cp /tmp/newdemo-all-classes newDemo.java26.finalfields.Java26FinalMeansFinalDemo
```

## Suggested live demo order

1. Java 8: lambdas, streams, optional.
2. Java 10/11: `var`, HTTP client, string APIs.
3. Java 14-17: switch expressions, records, sealed classes, pattern matching.
4. Java 19-21: virtual threads, pattern switch, record patterns, sequenced collections.
5. Java 22-25: unnamed variables, compact source files, scoped values, FFM API, gatherers.
6. Java 26: final fields, structured concurrency, primitive patterns, HTTP/3, lazy constants.

## Notes

- The `src/newDemo` folder is the main presentation-ready version of the code.
- Older demo folders may exist in `src`, but the current navigation and README
  files are focused on `src/newDemo`.
- Each feature README contains official Oracle documentation links. Some preview
  or design-focused features also include an official OpenJDK JEP link.
