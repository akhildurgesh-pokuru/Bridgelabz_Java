package Built_in_functions;


/*
 * Program to demonstrate date comparison methods.
 * It checks whether one date is before, after or equal to another.
 */

import java.time.LocalDate;

public class DateComparisonDemo {
    public static void main(String[] args) {

        LocalDate date1 = LocalDate.of(2026, 12, 10);
        LocalDate date2 = LocalDate.of(2026, 12, 25);

        // Checks whether date1 is before date2
        System.out.println("Is Before: " + date1.isBefore(date2));

        // Checks whether date1 is after date2
        System.out.println("Is After: " + date1.isAfter(date2));

        // Checks whether both dates are equal
        System.out.println("Is Equal: " + date1.isEqual(date2));
    }
}

