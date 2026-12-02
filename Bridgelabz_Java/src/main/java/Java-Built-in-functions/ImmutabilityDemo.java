package Built_in_functions;


/*
 * Program to demonstrate immutability of LocalDate.
 * It shows that date operations create new objects without changing the original.
 */

import java.time.LocalDate;

public class ImmutabilityDemo {
    public static void main(String[] args) {

        // Creates the original date
        LocalDate originalDate = LocalDate.of(2026, 12, 2);

        // Creates a new date by adding 5 days
        LocalDate newDate = originalDate.plusDays(5);

        // Displays both dates
        System.out.println("Original Date: " + originalDate);
        System.out.println("New Date: " + newDate);
    }
}
