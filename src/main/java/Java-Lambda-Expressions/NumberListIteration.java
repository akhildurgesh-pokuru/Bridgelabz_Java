
import java.util.*;
import java.util.function.Consumer;

// Approach 1: Proper Class
class MyConsumer implements Consumer<Integer> {

    @Override
    public void accept(Integer n) {
        System.out.println("Proper Class: " + n);
    }
}

public class NumberListIteration {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(10, 20, 30, 40, 50);

        // Method 1: Using Proper Class
        MyConsumer obj = new MyConsumer();

        numbers.forEach(obj);

        System.out.println("----------------");

        // Method 2: Using Anonymous Class
        numbers.forEach(new Consumer<Integer>() {

            @Override
            public void accept(Integer n) {
                System.out.println("Anonymous Class: " + n);
            }
        });

        System.out.println("----------------");

        // Method 3: Using Lambda Expression
        numbers.forEach(n -> {
            System.out.println("Lambda Expression: " + n);
        });
    }
}
