# Java 10/11 presentation demos

Java 10/11 is the "modern baseline after Java 8" part of the presentation.

Main story:

- Java 10 added `var` for local-variable type inference.
- Java 11 became the next major LTS baseline after Java 8.
- Java 11 added a standard modern HTTP Client to the JDK.
- Java 11 improved everyday String APIs.
- Java 11 can run a single source file directly.

Recommended live order:

1. `var/Java10VarDemo.java`
2. `httpclient/Java11HttpClientDemo.java`
3. `stringapi/Java11StringApiDemo.java` as a short extra.
4. `singlefile/SingleFileDemo.java` as a terminal command demo.

The demo classes contain the presentation scenario. Models, sample data, and
server helpers are placed in separate files.

## Official documentation

- [Oracle Java SE 10 language updates: local-variable type inference](https://docs.oracle.com/javase/10/language/toc.htm)
- [Oracle Java SE 11 language changes](https://docs.oracle.com/en/java/javase/11/language/java-language-changes-release.html)
- [Java 11 HttpClient API package](https://docs.oracle.com/en/java/javase/11/docs/api/java.net.http/java/net/http/package-summary.html)
- [Java launcher source-file mode](https://docs.oracle.com/en/java/javase/11/tools/java.html)
