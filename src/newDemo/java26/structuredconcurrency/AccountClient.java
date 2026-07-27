package newDemo.java26.structuredconcurrency;

/**
 * Simulated client that fetches account status for the structured-concurrency demo.
 *
 * Key methods:
 * - fetchAccountStatus(): simulates fetching account status.
 */
class AccountClient {
    String fetchAccountStatus(int userId) throws InterruptedException {
        Thread.sleep(80);
        return "user " + userId + ": active";
    }
}
