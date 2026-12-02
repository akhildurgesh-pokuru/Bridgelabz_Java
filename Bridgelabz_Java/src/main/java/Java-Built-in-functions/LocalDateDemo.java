package Built_in_functions;
/*
 * Program to demonstrate LocalDate in Java.
 * It retrieves the current date and creates a specific date.
 */

import java.time.LocalDate;

public class LocalDateDemo {
    public static void main(String[] args) {

        // Gets the current date
        LocalDate date = LocalDate.now();
        System.out.println("Current Date: " + date);

        // Creates a specific date
        LocalDate specificDate = LocalDate.of(2026, 12, 25);
        System.out.println("Specific Date: " + specificDate);

        // Gets individual date components
        System.out.println("Year: " + date.getYear());
        System.out.println("Month: " + date.getMonthValue());
        System.out.println("Day: " + date.getDayOfMonth());
    }
}
