package newDemo.java26.http3;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;

/**
 * Presentation demo for JEP 517 HTTP/3. It shows HTTP/3 as an opt-in version on the standard HttpClient API.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 */
public class Java26Http3ClientDemo {

    public static void main(String[] args) {
        System.out.println("=== JEP 517: HTTP/3 for the HTTP Client API ===");

        HttpClient defaultClient = HttpClient.newHttpClient();
        System.out.println("Default preferred version: " + defaultClient.version());

        System.out.println();
        System.out.println("=== Opt in to HTTP/3 ===");

        HttpClient http3Client = Http3RequestFactory.http3Client();
        HttpRequest request = Http3RequestFactory.http3Request(URI.create("https://google.com/"));

        System.out.println("Client preferred version:  " + http3Client.version());
        System.out.println("Request preferred version: " + request.version().orElse(HttpClient.Version.HTTP_2));
        System.out.println("Request URI:               " + request.uri());

        System.out.println();
        System.out.println("Presentation point:");
        System.out.println("HTTP/3 is opt-in. Real protocol negotiation depends on server support.");
        System.out.println("Java 26 extends the existing Java 11 HttpClient API.");
    }
}
