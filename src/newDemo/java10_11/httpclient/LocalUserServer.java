package newDemo.java10_11.httpclient;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Tiny local HTTP server used by the Java 11 HttpClient demo. It makes the demo deterministic and independent of internet access.
 *
 * Key methods:
 * - start(): starts the local helper server or creates a timing instance.
 * - userUri(): builds the local user endpoint URI.
 * - close(): stops the local server and shuts down its executor.
 */
class LocalUserServer implements AutoCloseable {
    private final HttpServer server;
    private final ExecutorService executor;

    private LocalUserServer(HttpServer server, ExecutorService executor) {
        this.server = server;
        this.executor = executor;
    }

    static LocalUserServer start() throws IOException {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 0), 0);

        server.createContext("/users/11", new JsonUserHandler());
        server.setExecutor(executor);
        server.start();

        return new LocalUserServer(server, executor);
    }

    URI userUri(int userId) {
        return URI.create("http://localhost:" + server.getAddress().getPort() + "/users/" + userId);
    }

    @Override
    public void close() {
        server.stop(0);
        executor.shutdownNow();
    }
}
