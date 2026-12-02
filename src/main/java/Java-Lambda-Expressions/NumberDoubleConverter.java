
import java.util.*;
import java.util.function.Function;

public class NumberDoubleConverter {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(10, 20, 30, 40, 50);

        // Function to convert Integer into Double
        Function<Integer, Double> doubleFunction =
                n -> n.doubleValue();

        // Iterate and print double values
        numbers.forEach(n -> {

            double result = doubleFunction.apply(n);

            System.out.println("Original Number: " + n);

            System.out.println("Double Value: " + result);

            System.out.println("----------------");
        });
    }
}
