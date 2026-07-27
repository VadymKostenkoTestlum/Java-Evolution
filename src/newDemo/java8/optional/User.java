package newDemo.java8.optional;

/**
 * Small user model used in Optional or record-pattern demos. It carries user identity and profile data for the examples.
 *
 * Key methods:
 * - getId(): returns the id field.
 * - getDisplayName(): returns the display name.
 * - getEmail(): returns the email value, which may be null in the old API example.
 * - isActive(): returns whether the sample user is active.
 */
public class User {
    private final int id;
    private final String displayName;
    private final String email;
    private final boolean active;

    User(int id, String displayName, String email, boolean active) {
        this.id = id;
        this.displayName = displayName;
        this.email = email;
        this.active = active;
    }

    int getId() {
        return id;
    }

    String getDisplayName() {
        return displayName;
    }

    String getEmail() {
        return email;
    }

    boolean isActive() {
        return active;
    }
}
