
import java.util.*;
import java.util.function.Predicate;

public class EvenNumberFilter {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(10, 15, 20, 25, 30, 35, 40, 45);

        // Predicate to check even numbers
        Predicate<Integer> isEvenFunction =
                n -> n % 2 == 0;

        // Iterate through the list
        numbers.forEach(n -> {

            if (isEvenFunction.test(n)) {

                System.out.println("Even Number: " + n);

            }

        });
    }
}
