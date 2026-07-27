package newDemo.java8.lambdas;

@FunctionalInterface
/**
 * Custom Java 8 functional interface used by the lambdas demo. It represents a discount rule that receives a price and returns the adjusted price.
 *
 * Implementations/records use this interface as the shared demo contract.
 */
interface DiscountPolicy {
    double apply(double price);
}
