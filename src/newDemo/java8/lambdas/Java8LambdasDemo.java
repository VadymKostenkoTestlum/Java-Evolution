package newDemo.java8.lambdas;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Presentation demo for Java 8 lambdas and functional interfaces. It shows the transition from anonymous classes to lambdas, then connects lambdas to custom and built-in functional interfaces.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - anonymousClassVsLambda(): compares pre-Java-8 anonymous class syntax with a Java 8 lambda.
 * - customFunctionalInterface(): shows a custom @FunctionalInterface and passes discount rules as lambdas.
 * - builtInFunctionalInterfaces(): demonstrates Predicate, Function, Consumer, and Supplier.
 * - methodReferences(): compares simple lambdas with method references.
 * - showFinalPrice(): applies a DiscountPolicy and prints the calculated final price.
 */
public class Java8LambdasDemo {

    public static void main(String[] args) {
        anonymousClassVsLambda();
        customFunctionalInterface();
        builtInFunctionalInterfaces();
        methodReferences();
    }

    private static void anonymousClassVsLambda() {
        System.out.println("=== 1. Anonymous class vs lambda ===");

        // Before Java 8: to pass behavior, we often used an anonymous class.
        // The useful behavior is one line, but the syntax around it is heavy.
        Runnable oldStyleTask = new Runnable() {
            @Override
            public void run() {
                System.out.println("Running with anonymous class");
            }
        };

        oldStyleTask.run();

        // Java 8: a lambda is a compact implementation of a functional interface.
        // Runnable has one abstract method: run().
        Runnable lambdaTask = () -> System.out.println("Running with lambda");
        lambdaTask.run();

        // Important presentation point:
        // A lambda always has a target type. Here the target type is Runnable.
        // The lambda itself is not "dynamic"; Java still knows the static type.
        System.out.println();
    }

    private static void customFunctionalInterface() {
        System.out.println("=== 2. Custom functional interface ===");

        DiscountPolicy vipDiscount = price -> price * 0.80;
        DiscountPolicy regularDiscount = price -> price * 0.95;

        showFinalPrice("VIP customer", 100.0, vipDiscount);
        showFinalPrice("Regular customer", 100.0, regularDiscount);

        // We can also pass a lambda directly as a method argument.
        showFinalPrice("Black Friday customer", 100.0, price -> price * 0.50);

        // Presentation point:
        // We are passing a rule, not just data.
        // The method decides when to call the rule through policy.apply(...).
        System.out.println();
    }

    private static void builtInFunctionalInterfaces() {
        System.out.println("=== 3. Built-in functional interfaces ===");

        List<String> names = Arrays.asList(" Ada ", "Bob", " Grace ", "Linus");

        // Predicate<T>: accepts T, returns boolean.
        // Streams use Predicate in filter(...).
        Predicate<String> hasLongName = name -> name.trim().length() > 3;

        // Function<T, R>: accepts T, returns R.
        // Streams use Function in map(...).
        Function<String, String> normalize = name -> name.trim().toUpperCase(Locale.ROOT);

        // Consumer<T>: accepts T, returns nothing.
        // Streams use Consumer in forEach(...).
        Consumer<String> printer = name -> System.out.println("- " + name);

        // Supplier<T>: accepts nothing, returns T.
        // Useful for fallback values and lazy creation.
        Supplier<String> fallbackName = () -> "UNKNOWN";

        for (String name : names) {
            if (hasLongName.test(name)) {
                String normalizedName = normalize.apply(name);
                printer.accept(normalizedName);
            }
        }

        System.out.println("Fallback: " + fallbackName.get());

        // Presentation point:
        // Predicate, Function, Consumer, and Supplier are the vocabulary that
        // makes APIs such as Streams possible.
        System.out.println();
    }

    private static void methodReferences() {
        System.out.println("=== 4. Method references ===");

        List<String> names = Arrays.asList("Ada", "Grace", "Linus");

        System.out.println("Lambda style:");
        names.forEach(name -> System.out.println(name));

        System.out.println("Method reference style:");
        names.forEach(System.out::println);

        // Method references are shorter when the lambda only calls an existing method.
        // Use normal lambdas when the logic is more explicit or easier to read.
        System.out.println();
    }

    private static void showFinalPrice(String customerType, double price, DiscountPolicy policy) {
        double finalPrice = policy.apply(price);
        System.out.printf(Locale.US, "%s pays %.2f%n", customerType, finalPrice);
    }
}
