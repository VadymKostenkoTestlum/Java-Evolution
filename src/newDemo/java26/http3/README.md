# JEP 517: HTTP/3 for HttpClient

What this demo shows:

- Java 11 `HttpClient`;
- Java 26 `HttpClient.Version.HTTP_3`;
- HTTP/3 as an opt-in preferred version;
- request-level preferred version.

Main message:

Java 26 evolves the existing Java 11 HTTP Client API instead of introducing a
separate HTTP/3 client.

Files:

- `Java26Http3ClientDemo.java` - presentation scenario.
- `Http3RequestFactory.java` - request/client factory helper.

## Official documentation

- [HttpClient](https://docs.oracle.com/en/java/javase/26/docs/api/java.net.http/java/net/http/HttpClient.html)
- [HttpClient.Version](https://docs.oracle.com/en/java/javase/26/docs/api/java.net.http/java/net/http/HttpClient.Version.html)
- [HttpRequest](https://docs.oracle.com/en/java/javase/26/docs/api/java.net.http/java/net/http/HttpRequest.html)
- [JEP 517: HTTP/3 for the HTTP Client API](https://openjdk.org/jeps/517)
