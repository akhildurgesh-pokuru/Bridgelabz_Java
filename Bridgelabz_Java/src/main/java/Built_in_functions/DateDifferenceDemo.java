package Built_in_functions;


/*
 * Program to demonstrate date difference using ChronoUnit.
 * It calculates the difference between two dates in days and months.
 */

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateDifferenceDemo {
    public static void main(String[] args) {

        LocalDate date1 = LocalDate.of(2026, 12, 2);
        LocalDate date2 = LocalDate.of(2027, 2, 2);

        // Calculates difference in days
        long days = ChronoUnit.DAYS.between(date1, date2);
        System.out.println("Difference in Days: " + days);

        // Calculates difference in months
        long months = ChronoUnit.MONTHS.between(date1, date2);
        System.out.println("Difference in Months: " + months);

        // Calculates difference in years
        long years = ChronoUnit.YEARS.between(date1, date2);
        System.out.println("Difference in Years: " + years);
    }
}

