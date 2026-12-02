
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/*
 * This program calculates a customer's exact age using the Java 8 Date and Time API.
 * It checks account eligibility and calculates the next birthday and remaining days.
 */

public class CustomerAgeVerifier {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine().trim();

            if (name.isEmpty()) {
                throw new IllegalArgumentException(
                    "Customer name cannot be empty");
            }

            System.out.print("Enter Date of Birth (yyyy-MM-dd): ");
            LocalDate dob = LocalDate.parse(sc.nextLine());

            System.out.print("Enter Reference Date (yyyy-MM-dd): ");
            LocalDate today = LocalDate.parse(sc.nextLine());

            // Validate date of birth
            if (dob.isAfter(today)) {
                throw new IllegalArgumentException(
                    "Date of birth cannot be in the future");
            }

            Period age = Period.between(dob, today);

            if (age.getYears() > 120) {
                throw new IllegalArgumentException(
                    "Maximum accepted age is 120 years");
            }

            int years = age.getYears();
            int months = age.getMonths();
            int days = age.getDays();

            // Check eligibility
            String eligibility =
                    years >= 18 ? "ELIGIBLE" : "NOT ELIGIBLE";

            // Calculate next birthday
            int nextYear = today.getYear();

            LocalDate nextBirthday;

            if (dob.getMonthValue() == 2 && dob.getDayOfMonth() == 29) {

                // Treat February 29 as February 28 in non-leap years
                nextBirthday = Year.isLeap(nextYear)
                        ? LocalDate.of(nextYear, 2, 29)
                        : LocalDate.of(nextYear, 2, 28);

                if (!nextBirthday.isAfter(today)) {
                    nextYear++;

                    nextBirthday = Year.isLeap(nextYear)
                            ? LocalDate.of(nextYear, 2, 29)
                            : LocalDate.of(nextYear, 2, 28);
                }

            } else {

                nextBirthday = LocalDate.of(
                        nextYear,
                        dob.getMonthValue(),
                        dob.getDayOfMonth());

                if (!nextBirthday.isAfter(today)) {
                    nextBirthday = nextBirthday.plusYears(1);
                }
            }

            long remainingDays =
                    ChronoUnit.DAYS.between(today, nextBirthday);

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd MMMM yyyy");

            System.out.println("\n========== CUSTOMER REPORT ==========");

            System.out.println("Customer Name: " + name);

            System.out.println("Date of Birth: "
                    + dob.format(formatter));

            System.out.println("Current Age: "
                    + years + " Years, "
                    + months + " Months, "
                    + days + " Days");

            System.out.println("Account Eligibility: " + eligibility);

            System.out.println("Next Birthday: "
                    + nextBirthday.format(formatter));

            System.out.println("Days Remaining: "
                    + remainingDays + " Days");

            System.out.println("Birth Year Leap Year: "
                    + (dob.isLeapYear() ? "YES" : "NO"));

            System.out.println("=====================================");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
