package newDemo.java26.structuredconcurrency;

/**
 * Simulated client that fetches a user name for the structured-concurrency demo.
 *
 * Key methods:
 * - fetchUserName(): simulates fetching a user name.
 */
class UserClient {
    String fetchUserName(int userId) throws InterruptedException {
        Thread.sleep(120);
        return "user " + userId + ": Ada";
    }
}
