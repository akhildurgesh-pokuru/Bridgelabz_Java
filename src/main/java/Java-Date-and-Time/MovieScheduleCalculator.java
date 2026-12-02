
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/*
 * This program calculates movie ending date and time using Java 8 LocalDateTime.
 * It handles midnight, month-end and year-end transitions automatically.
 */

public class MovieScheduleCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Movie Name: ");
            String movieName = sc.nextLine().trim();

            if (movieName.isEmpty()) {
                throw new IllegalArgumentException(
                    "Movie name cannot be empty");
            }

            System.out.print("Enter Starting Date (yyyy-MM-dd): ");
            LocalDate date = LocalDate.parse(sc.nextLine());

            System.out.print("Enter Starting Time (HH:mm): ");
            LocalTime time = LocalTime.parse(sc.nextLine());

            System.out.print("Enter Duration Hours: ");
            long hours = Long.parseLong(sc.nextLine());

            System.out.print("Enter Duration Minutes: ");
            long minutes = Long.parseLong(sc.nextLine());

            if (hours < 0 || minutes < 0 || minutes > 59) {
                throw new IllegalArgumentException(
                    "Invalid movie duration");
            }

            long totalMinutes = (hours * 60) + minutes;

            if (totalMinutes < 1 || totalMinutes > 300) {
                throw new IllegalArgumentException(
                    "Duration must be between 1 and 300 minutes");
            }

            // Combine date and time
            LocalDateTime startDateTime =
                    LocalDateTime.of(date, time);

            // Calculate ending date and time
            LocalDateTime endDateTime =
                    startDateTime.plusMinutes(totalMinutes);

            // Calculate total duration
            Duration duration =
                    Duration.between(startDateTime, endDateTime);

            long totalHours = duration.toHours();
            long remainingMinutes =
                    duration.toMinutes() % 60;

            // Check whether movie ends on the next day
            String status = endDateTime.toLocalDate().isAfter(date)
                    ? "ENDS NEXT DAY"
                    : "SAME DAY";

            DateTimeFormatter dateFormat =
                    DateTimeFormatter.ofPattern("dd MMMM yyyy");

            DateTimeFormatter timeFormat =
                    DateTimeFormatter.ofPattern("hh:mm a");

            System.out.println("\n========== MOVIE SCHEDULE ==========");

            System.out.println("Movie Name: " + movieName);

            System.out.println("Starting Date: "
                    + date.format(dateFormat));

            System.out.println("Starting Time: "
                    + time.format(timeFormat));

            System.out.println("Movie Duration: "
                    + totalHours + " Hours "
                    + remainingMinutes + " Minutes");

            System.out.println("Ending Date: "
                    + endDateTime.toLocalDate().format(dateFormat));

            System.out.println("Ending Time: "
                    + endDateTime.toLocalTime().format(timeFormat));

            System.out.println("Show Status: " + status);

            System.out.println("===================================");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
