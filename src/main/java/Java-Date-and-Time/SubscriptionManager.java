
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

/*
 * This program manages monthly, quarterly and yearly subscriptions.
 * It calculates expiry dates, remaining validity, subscription status and renewal dates.
 */

public class SubscriptionManager {

    // Calculate expiry using calendar-based addition
    public static LocalDate calculateExpiry(
            LocalDate startDate, String plan) {

        switch (plan) {

            case "MONTHLY":
                return startDate.plusMonths(1);

            case "QUARTERLY":
                return startDate.plusMonths(3);

            case "YEARLY":
                return startDate.plusYears(1);

            default:
                throw new IllegalArgumentException(
                    "Invalid subscription plan");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Customer ID: ");
            String customerId = sc.nextLine().trim();

            System.out.print("Enter Customer Name: ");
            String customerName = sc.nextLine().trim();

            if (customerId.isEmpty() || customerName.isEmpty()) {
                throw new IllegalArgumentException(
                    "Customer details cannot be empty");
            }

            System.out.print("Enter Subscription Start Date (yyyy-MM-dd): ");
            LocalDate startDate = LocalDate.parse(sc.nextLine());

            System.out.print("Enter Plan (MONTHLY/QUARTERLY/YEARLY): ");
            String plan = sc.nextLine().trim().toUpperCase();

            System.out.print("Enter Current Date (yyyy-MM-dd): ");
            LocalDate currentDate = LocalDate.parse(sc.nextLine());

            // Validate plan
            if (!plan.equals("MONTHLY") &&
                !plan.equals("QUARTERLY") &&
                !plan.equals("YEARLY")) {

                throw new IllegalArgumentException("Invalid plan");
            }

            // Validate start date
            if (startDate.isAfter(currentDate)) {
                throw new IllegalArgumentException(
                    "Subscription start date cannot be in the future");
            }

            // Calculate expiry date
            LocalDate expiryDate =
                    calculateExpiry(startDate, plan);

            // Calculate remaining validity
            long remainingDays =
                    ChronoUnit.DAYS.between(currentDate, expiryDate);

            // Determine subscription status
            String status;

            if (currentDate.isAfter(expiryDate)) {
                status = "EXPIRED";
            } else if (remainingDays <= 7) {
                status = "EXPIRING SOON";
            } else {
                status = "ACTIVE";
            }

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd MMMM yyyy");

            System.out.println("\n========== SUBSCRIPTION REPORT ==========");

            System.out.println("Customer ID: " + customerId);
            System.out.println("Customer Name: " + customerName);
            System.out.println("Plan: " + plan);

            System.out.println("Start Date: "
                    + startDate.format(formatter));

            System.out.println("Expiry Date: "
                    + expiryDate.format(formatter));

            System.out.println("Current Date: "
                    + currentDate.format(formatter));

            System.out.println("Remaining Days: "
                    + Math.max(0, remainingDays));

            System.out.println("Subscription Status: " + status);

            System.out.println("Next Renewal Date: "
                    + expiryDate.format(formatter));

            // Optional renewal operation
            System.out.print("\nDo you want to renew? (yes/no): ");

            String choice = sc.nextLine().trim();

            if (choice.equalsIgnoreCase("yes")) {

                // Active subscriptions renew the day after expiry.
                // Expired subscriptions renew from the supplied current date.
                LocalDate renewalStart = currentDate.isAfter(expiryDate)
                        ? currentDate
                        : expiryDate.plusDays(1);

                LocalDate renewalExpiry =
                        calculateExpiry(renewalStart, plan);

                System.out.println("\n========== RENEWAL DETAILS ==========");

                System.out.println("Renewal Start Date: "
                        + renewalStart.format(formatter));

                System.out.println("Renewal Expiry Date: "
                        + renewalExpiry.format(formatter));

                System.out.println("Renewal Plan: " + plan);

                System.out.println("Renewal Status: SUCCESS");

                System.out.println("=====================================");
            }

            System.out.println("=========================================");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
