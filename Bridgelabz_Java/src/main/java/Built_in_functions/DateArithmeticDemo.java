package Built_in_functions;

/*
 * Program to demonstrate date arithmetic operations.
 * It adds and subtracts days, months and years from a date.
 */

import java.time.LocalDate;

public class DateArithmeticDemo {
    public static void main(String[] args) {

        LocalDate date = LocalDate.of(2026, 12, 2);

        System.out.println("Original Date: " + date);

        // Adds 10 days
        System.out.println("After 10 Days: " + date.plusDays(10));

        // Subtracts 5 days
        System.out.println("Before 5 Days: " + date.minusDays(5));

        // Adds 2 months
        System.out.println("After 2 Months: " + date.plusMonths(2));

        // Subtracts 2 months
        System.out.println("Before 2 Months: " + date.minusMonths(2));

        // Adds 1 year
        System.out.println("After 1 Year: " + date.plusYears(1));
    }
}

