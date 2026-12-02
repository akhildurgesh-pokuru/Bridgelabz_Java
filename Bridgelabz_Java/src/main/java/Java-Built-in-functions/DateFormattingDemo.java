package Built_in_functions;


/*
 * Program to demonstrate date formatting and parsing.
 * It converts dates into strings and strings into dates.
 */

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateFormattingDemo {
    public static void main(String[] args) {

        // Gets the current date
        LocalDate date = LocalDate.now();

        // Defines the required date format
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Converts date into formatted string
        String formattedDate = date.format(formatter);
        System.out.println("Formatted Date: " + formattedDate);

        // Converts string into LocalDate
        String dateString = "15-08-2026";

        LocalDate parsedDate =
                LocalDate.parse(dateString, formatter);

        System.out.println("Parsed Date: " + parsedDate);
    }
}
