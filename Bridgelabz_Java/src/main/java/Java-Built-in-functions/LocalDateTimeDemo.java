package Built_in_functions;


/*
 * Program to demonstrate LocalDateTime in Java.
 * It retrieves and creates date and time together.
 */

import java.time.LocalDateTime;

public class LocalDateTimeDemo {
    public static void main(String[] args) {

        // Gets the current date and time
        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println("Current Date and Time: " + dateTime);

        // Creates a specific date and time
        LocalDateTime specificDateTime =
                LocalDateTime.of(2026, 12, 25, 10, 30);

        System.out.println("Specific Date and Time: " + specificDateTime);
    }
}
