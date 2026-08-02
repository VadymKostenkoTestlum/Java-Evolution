package newDemo.java8.optional;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * In-memory repository for the Optional demo. It exposes both an old null-returning API and a Java 8 Optional-returning API.
 *
 * Key methods:
 * - findByIdOldStyle(): returns a user or null to model pre-Optional APIs.
 * - findById(): returns Optional<User> to make absence explicit.
 */
public class UserRepository {
    private final Map<Integer, User> users = new HashMap<Integer, User>();

    UserRepository() {
        users.put(11, new User(11, "Ada Lovelace", "ADA@EXAMPLE.COM", true));
        users.put(7, new User(7, "Grace Hopper", null, false));
    }

    User findByIdOldStyle(int id) {
        return users.get(id);
    }

    Optional<User> findById(int id) {
        return Optional.ofNullable(users.get(id));
    }
}
