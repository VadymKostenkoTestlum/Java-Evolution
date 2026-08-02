package newDemo.java10_11.httpclient;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/**
 * HTTP handler used by LocalUserServer. It returns a small JSON user response for the client demo.
 *
 * Key methods:
 * - handle(): writes the JSON response for the local HTTP endpoint.
 */
class JsonUserHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        byte[] responseBody = "{\"id\":11,\"name\":\"Ada Lovelace\",\"active\":true}"
                .getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(200, responseBody.length);

        try (OutputStream body = exchange.getResponseBody()) {
            body.write(responseBody);
        }
    }
}
