package newDemo.java26.structuredconcurrency;

/**
 * Simulated client that fetches recommendations and can fail to demonstrate structured failure handling.
 *
 * Key methods:
 * - fetchRecommendation(): simulates fetching recommendations and optionally fails.
 */
class RecommendationClient {
    String fetchRecommendation(int userId, boolean fail) throws InterruptedException {
        Thread.sleep(160);
        if (fail) {
            throw new IllegalStateException("recommendation service is unavailable");
        }
        return "user " + userId + ": try Java 26 previews carefully";
    }
}
