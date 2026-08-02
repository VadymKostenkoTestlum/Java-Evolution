package newDemo.java10_11.httpclient;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;

/**
 * Presentation demo for Java 11 HttpClient. It creates a standard client and performs synchronous and asynchronous requests against a local test server.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - createStandardClient(): builds a standard Java 11 HttpClient and request.
 * - synchronousRequest(): executes a blocking client.send request.
 * - asynchronousRequest(): executes a sendAsync request and handles CompletableFuture output.
 */
public class Java11HttpClientDemo {

    public static void main(String[] args) throws Exception {
        try (LocalUserServer server = LocalUserServer.start()) {
            URI userUri = server.userUri(11);

            createStandardClient(userUri);
            synchronousRequest(userUri);
            asynchronousRequest(userUri);
        }
    }

    private static void createStandardClient(URI userUri) {
        System.out.println("=== 1. Java 11: standard HttpClient ===");

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(2))
                .build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(userUri)
                .timeout(Duration.ofSeconds(2))
                .header("Accept", "application/json")
                .GET()
                .build();

        System.out.println("Client preferred version: " + client.version());
        System.out.println("Request URI:              " + request.uri());
        System.out.println();
    }

    private static void synchronousRequest(URI userUri) throws Exception {
        System.out.println("=== 2. Synchronous request ===");

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(userUri)
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("Status: " + response.statusCode());
        System.out.println("Body:   " + response.body());
        System.out.println();
    }

    private static void asynchronousRequest(URI userUri) {
        System.out.println("=== 3. Asynchronous request ===");

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(userUri)
                .GET()
                .build();

        CompletableFuture<Void> asyncFlow = client
                .sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenAccept(body -> System.out.println("Async body: " + body));

        asyncFlow.join();

        // Presentation point:
        // Java 11 introduced this standard client.
        // Java 26 extends the same API with HttpClient.Version.HTTP_3.
        System.out.println();
    }
}
