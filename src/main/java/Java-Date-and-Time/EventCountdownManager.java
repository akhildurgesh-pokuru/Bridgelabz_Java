
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

/*
 * This program calculates event dates using the Java 8 LocalDate API.
 * It displays the event weekday, total days, leap-year status and remaining days.
 */

public class EventCountdownManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Event Name: ");
            String eventName = sc.nextLine().trim();

            if (eventName.isEmpty()) {
                throw new IllegalArgumentException(
                    "Event name cannot be empty");
            }

            System.out.print("Enter Registration Date (yyyy-MM-dd): ");
            LocalDate registrationDate =
                    LocalDate.parse(sc.nextLine());

            System.out.print("Enter Days Until Event: ");
            int days = Integer.parseInt(sc.nextLine());

            if (days < 1 || days > 365) {
                throw new IllegalArgumentException(
                    "Days must be between 1 and 365");
            }

            // Calculate event date
            LocalDate eventDate = registrationDate.plusDays(days);

            // Calculate total days between dates
            long totalDays = ChronoUnit.DAYS.between(
                    registrationDate, eventDate);

            // Check leap year
            boolean leapYear = eventDate.isLeapYear();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd MMMM yyyy");

            System.out.println("\n========== EVENT DETAILS ==========");

            System.out.println("Event Name: " + eventName);

            System.out.println("Registration Date: "
                    + registrationDate.format(formatter));

            System.out.println("Event Date: "
                    + eventDate.format(formatter));

            System.out.println("Event Day: "
                    + eventDate.getDayOfWeek());

            System.out.println("Total Days Between Registration and Event: "
                    + totalDays);

            System.out.println("Event Year: "
                    + eventDate.getYear());

            System.out.println("Leap Year: "
                    + (leapYear ? "YES" : "NO"));

            // Optional reference date for countdown
            System.out.print("Enter Reference Date (yyyy-MM-dd): ");
            LocalDate referenceDate = LocalDate.parse(sc.nextLine());

            long remainingDays = ChronoUnit.DAYS.between(
                    referenceDate, eventDate);

            System.out.println("Remaining Days: "
                    + remainingDays);

            System.out.println("===================================");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
