
@FunctionalInterface
interface MathOperation {
    double calculate(double a, double b);
}

public class MathResultApp {

    public static void printResult(
            double a,
            double b,
            String operation,
            MathOperation function) {

        double result = function.calculate(a, b);

        System.out.println(operation + " Result: " + result);
    }

    public static void main(String[] args) {

        // Lambda Expressions
        MathOperation add = (a, b) -> a + b;

        MathOperation subtract = (a, b) -> a - b;

        MathOperation divide = (a, b) -> a / b;

        // Passing Lambda Functions as arguments
        printResult(20, 5, "Addition", add);

        printResult(20, 5, "Subtraction", subtract);

        if (5 != 0) {
            printResult(20, 5, "Division", divide);
        }
    }
}
