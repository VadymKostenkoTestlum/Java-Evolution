package newDemo.java26.http3;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.time.Duration;

/**
 * Factory/helper that builds an HTTP/3-preferred HttpClient and HttpRequest.
 *
 * Key methods:
 * - http3Client(): builds an HttpClient that prefers HTTP/3.
 * - http3Request(): builds an HttpRequest that prefers HTTP/3.
 */
class Http3RequestFactory {
    private Http3RequestFactory() {
    }

    static HttpClient http3Client() {
        return HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_3)
                .connectTimeout(Duration.ofSeconds(3))
                .build();
    }

    static HttpRequest http3Request(URI uri) {
        return HttpRequest.newBuilder()
                .uri(uri)
                .version(HttpClient.Version.HTTP_3)
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();
    }
}
