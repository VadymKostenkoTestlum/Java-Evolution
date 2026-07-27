package newDemo.java26.finalfields;

import java.lang.reflect.Field;

/**
 * Reflection helper used only for the final-field demo. It intentionally mutates a private final field to show the Java 26 warning.
 *
 * Key methods:
 * - changeName(): uses reflection to mutate User.name for the final-field warning demo.
 */
class FinalFieldMutator {
    private FinalFieldMutator() {
    }

    static void changeName(User user, String newName) throws ReflectiveOperationException {
        Field nameField = User.class.getDeclaredField("name");
        nameField.setAccessible(true);
        nameField.set(user, newName);
    }
}
