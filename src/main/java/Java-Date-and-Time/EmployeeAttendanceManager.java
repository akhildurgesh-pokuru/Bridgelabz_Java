
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/*
 * This program manages employee attendance using the Java 8 Date and Time API.
 * It calculates working hours, checks late arrival and verifies completion of 8 working hours.
 */

public class EmployeeAttendanceManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Employee ID: ");
            String id = sc.nextLine().trim();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine().trim();

            if (id.isEmpty() || name.length() < 3) {
                throw new IllegalArgumentException("Invalid employee details");
            }

            System.out.print("Enter Attendance Date (yyyy-MM-dd): ");
            LocalDate date = LocalDate.parse(sc.nextLine());

            System.out.print("Enter Check-in Time (HH:mm): ");
            LocalTime checkIn = LocalTime.parse(sc.nextLine());

            System.out.print("Enter Check-out Time (HH:mm): ");
            LocalTime checkOut = LocalTime.parse(sc.nextLine());

            // Validate checkout time
            if (!checkOut.isAfter(checkIn)) {
                throw new IllegalArgumentException(
                    "Check-out must be after check-in");
            }

            // Calculate working duration
            Duration duration = Duration.between(checkIn, checkOut);

            if (duration.toHours() > 16) {
                throw new IllegalArgumentException(
                    "Working duration cannot exceed 16 hours");
            }

            long hours = duration.toHours();
            long minutes = duration.toMinutes() % 60;

            // Check employee arrival status
            LocalTime officeStart = LocalTime.of(9, 0);

            String arrivalStatus =
                    !checkIn.isAfter(officeStart) ? "ON TIME" : "LATE";

            // Check required working hours
            Duration required = Duration.ofHours(8);

            String workingStatus;
            long remainingHours = 0;
            long remainingMinutes = 0;

            if (duration.compareTo(required) >= 0) {
                workingStatus = "COMPLETED";
            } else {
                workingStatus = "INSUFFICIENT";

                Duration remaining = required.minus(duration);

                remainingHours = remaining.toHours();
                remainingMinutes = remaining.toMinutes() % 60;
            }

            // Format date and time
            DateTimeFormatter dateFormat =
                    DateTimeFormatter.ofPattern("dd MMMM yyyy");

            DateTimeFormatter timeFormat =
                    DateTimeFormatter.ofPattern("hh:mm a");

            // Display attendance report
            System.out.println("\n========== ATTENDANCE REPORT ==========");

            System.out.println("Employee ID: " + id);
            System.out.println("Employee Name: " + name);
            System.out.println("Attendance Date: " + date.format(dateFormat));
            System.out.println("Day: " + date.getDayOfWeek());

            System.out.println("Check-in Time: " +
                    checkIn.format(timeFormat));

            System.out.println("Check-out Time: " +
                    checkOut.format(timeFormat));

            System.out.println("Arrival Status: " + arrivalStatus);

            System.out.println("Total Working Hours: "
                    + hours + " Hours " + minutes + " Minutes");

            System.out.println("Required Working Hours: 8 Hours");

            System.out.println("Working Hours Status: " + workingStatus);

            if (workingStatus.equals("INSUFFICIENT")) {
                System.out.println("Remaining Duration: "
                        + remainingHours + " Hours "
                        + remainingMinutes + " Minutes");
            }

            System.out.println("======================================");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
