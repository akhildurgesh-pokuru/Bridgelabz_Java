/*
 * Demonstrates the @FunctionalInterface annotation.
 * It ensures that an interface contains exactly one
 * abstract method, making it usable with lambda expressions.
 */

@FunctionalInterface
interface Calculator {

    int calculate(int a, int b);

}

public class FunctionalInterfaceExample {

    public static void main(String[] args) {

        // Implementing the interface using a lambda expression.
        Calculator addition = (a, b) -> a + b;

        Calculator multiplication = (a, b) -> a * b;

        System.out.println("Addition: " +
                addition.calculate(10, 20));

        System.out.println("Multiplication: " +
                multiplication.calculate(10, 20));
    }
}