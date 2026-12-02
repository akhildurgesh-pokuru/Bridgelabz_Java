
@FunctionalInterface
interface MathOperation {
    double calculate(double a, double b);
}

public class MathOperationsApp {

    public static void main(String[] args) {

        // Addition
        MathOperation add = (a, b) -> a + b;

        // Subtraction
        MathOperation subtract = (a, b) -> a - b;

        // Division
        MathOperation divide = (a, b) -> a / b;

        double a = 20;
        double b = 5;

        System.out.println("Addition: " + add.calculate(a, b));

        System.out.println("Subtraction: " + subtract.calculate(a, b));

        if (b != 0) {
            System.out.println("Division: " + divide.calculate(a, b));
        } else {
            System.out.println("Cannot divide by zero");
        }
    }
}
