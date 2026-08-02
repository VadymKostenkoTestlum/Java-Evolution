# Java 11: HTTP Client

What this demo shows:

- Java 11 added `java.net.http.HttpClient` as a standard JDK API;
- synchronous request with `client.send(...)`;
- asynchronous request with `client.sendAsync(...)`;
- async API returns `CompletableFuture`;
- this API later evolves in Java 26 with HTTP/3 support.

Main message:

Java 11 gave the JDK a modern HTTP Client. Java 26 continues this story by
adding HTTP/3 to the same API.

Files:

- `Java11HttpClientDemo.java` - presentation scenario.
- `LocalUserServer.java` - tiny local server for deterministic demo runs.
- `JsonUserHandler.java` - HTTP handler returning JSON.

## Official documentation

- [HttpClient](https://docs.oracle.com/en/java/javase/11/docs/api/java.net.http/java/net/http/HttpClient.html)
- [HttpRequest](https://docs.oracle.com/en/java/javase/11/docs/api/java.net.http/java/net/http/HttpRequest.html)
- [HttpResponse](https://docs.oracle.com/en/java/javase/11/docs/api/java.net.http/java/net/http/HttpResponse.html)
- [CompletableFuture](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/CompletableFuture.html)
- [HttpServer](https://docs.oracle.com/en/java/javase/11/docs/api/jdk.httpserver/com/sun/net/httpserver/HttpServer.html)
