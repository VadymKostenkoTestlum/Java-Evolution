package newDemo.java26.lazyconstants;

import java.lang.LazyConstant;

/**
 * Presentation demo for JEP 526 Lazy Constants. It shows lazy initialization before and after the first get call.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 */
public class Java26LazyConstantsDemo {

    private static final LazyConstant<ServiceConfig> CONFIG =
            LazyConstant.of(ServiceConfigLoader::load);

    public static void main(String[] args) {
        System.out.println("=== JEP 526: Lazy Constants ===");

        System.out.println("Initialized before get(): " + CONFIG.isInitialized());

        System.out.println();
        System.out.println("First access:");
        ServiceConfig first = CONFIG.get();
        System.out.println(first);
        System.out.println("Initialized after get():  " + CONFIG.isInitialized());

        System.out.println();
        System.out.println("Second access:");
        ServiceConfig second = CONFIG.get();
        System.out.println(second);

        System.out.println();
        System.out.println("Same object: " + (first == second));
        System.out.println("Initialization count: " + ServiceConfigLoader.initializationCount());

        // Presentation point:
        // The supplier runs only once.
        // This makes lazy initialization explicit instead of hiding it in custom locking code.
    }
}
