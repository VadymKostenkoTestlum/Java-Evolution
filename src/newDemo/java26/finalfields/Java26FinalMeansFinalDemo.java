package newDemo.java26.finalfields;

/**
 * Presentation demo for JEP 500. It shows reflective mutation of a final field, Java 26 warnings, and strict deny behavior.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 */
public class Java26FinalMeansFinalDemo {

    public static void main(String[] args) throws Exception {
        //--illegal-final-field-mutation=deny
        System.out.println("=== JEP 500: Prepare to Make Final Mean Final ===");

        User user = new User("Ada Lovelace");
        System.out.println("Before reflection: " + user);

        System.out.println();
        System.out.println("Trying to mutate a final field through deep reflection...");

        try {
            // In Java 26 this is still allowed by default, but the runtime warns.
            // With --illegal-final-field-mutation=deny, this throws an exception.
            FinalFieldMutator.changeName(user, "Grace Hopper");
            System.out.println("After reflection:  " + user);
        } catch (ReflectiveOperationException | RuntimeException e) {
            System.out.println("Mutation was rejected: " + e.getClass().getSimpleName());
            System.out.println("Message: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Presentation point:");
        System.out.println("If a field is final, libraries and the JVM should be able to trust it.");
        System.out.println("Java 26 starts moving final-field mutation from tolerated behavior toward restricted behavior.");
    }
}
