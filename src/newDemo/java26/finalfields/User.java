package newDemo.java26.finalfields;

/**
 * Small user model used in Optional or record-pattern demos. It carries user identity and profile data for the examples.
 *
 * Key methods:
 * - getName(): returns the name field.
 * - toString(): returns readable demo output.
 */
final class User {
    private final String name;

    User(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "User{name='" + name + "'}";
    }
}
