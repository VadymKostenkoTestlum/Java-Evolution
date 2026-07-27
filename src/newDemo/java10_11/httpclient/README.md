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
