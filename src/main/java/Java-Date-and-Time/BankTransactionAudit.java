import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

/*
 * Converts transactions from different time zones into a common timeline.
 * Sorts transactions by Instant and identifies pairs occurring within
 * five minutes, including transactions at exactly the same instant.
 */
public class BankTransactionAudit {

    static class Transaction {
        String transactionId;
        String customerId;
        double amount;
        LocalDateTime localDateTime;
        ZoneId zone;
        Instant instant;

        Transaction(String id, String customerId, double amount,
                    LocalDateTime localDateTime, ZoneId zone) {
            this.transactionId = id;
            this.customerId = customerId;
            this.amount = amount;
            this.localDateTime = localDateTime;
            this.zone = zone;
            this.instant = localDateTime.atZone(zone).toInstant();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            List<Transaction> transactions = new ArrayList<>();
            Set<String> transactionIds = new HashSet<>();

            System.out.print("Number of Transactions (1-100): ");
            int count = Integer.parseInt(sc.nextLine());

            if (count < 1 || count > 100) {
                throw new IllegalArgumentException(
                    "Number of transactions must be between 1 and 100.");
            }

            for (int i = 0; i < count; i++) {
                System.out.println("\nTransaction " + (i + 1));

                System.out.print("Transaction ID: ");
                String id = sc.nextLine();

                System.out.print("Customer ID: ");
                String customerId = sc.nextLine();

                System.out.print("Amount: ");
                double amount = Double.parseDouble(sc.nextLine());

                System.out.print("Local Date-Time (yyyy-MM-ddTHH:mm:ss): ");
                LocalDateTime localTime =
                        LocalDateTime.parse(sc.nextLine());

                System.out.print("Time Zone ID: ");
                ZoneId zone = ZoneId.of(sc.nextLine());

                if (id.trim().isEmpty() || customerId.trim().isEmpty()) {
                    throw new IllegalArgumentException("IDs cannot be empty.");
                }

                if (!transactionIds.add(id)) {
                    throw new IllegalArgumentException("Duplicate transaction ID: " + id);
                }

                if (amount <= 0 || Double.isNaN(amount) ||
                    Double.isInfinite(amount)) {
                    throw new IllegalArgumentException("Amount must be positive.");
                }

                transactions.add(
                    new Transaction(id, customerId, amount, localTime, zone));
            }

            System.out.print("\nDisplay Zone ID: ");
            ZoneId displayZone = ZoneId.of(sc.nextLine());

            // Sort using the actual global instant, not local time strings.
            transactions.sort(Comparator.comparing(t -> t.instant));

            DateTimeFormatter localFormat =
                    DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss");

            System.out.println("\n========== BANK AUDIT REPORT ==========");
            System.out.println("\nChronological UTC Timeline:");

            for (Transaction t : transactions) {
                System.out.println(t.transactionId + " " +
                        t.instant.atZone(ZoneOffset.UTC));
            }

            System.out.println("\nClose Transaction Pairs (5 minutes or less):");

            // Compare every pair because nearby transactions may not be adjacent
            // in the original input list.
            for (int i = 0; i < transactions.size(); i++) {
                for (int j = i + 1; j < transactions.size(); j++) {

                    Transaction a = transactions.get(i);
                    Transaction b = transactions.get(j);

                    Duration difference =
                            Duration.between(a.instant, b.instant).abs();

                    if (difference.compareTo(Duration.ofMinutes(5)) <= 0) {
                        System.out.println(a.transactionId + " & " +
                                b.transactionId + " : " +
                                difference.toMinutes() + " minutes");
                    }
                }
            }

            System.out.println("\nSame Instant:");

            for (int i = 0; i < transactions.size(); i++) {
                for (int j = i + 1; j < transactions.size(); j++) {
                    Transaction a = transactions.get(i);
                    Transaction b = transactions.get(j);

                    if (a.instant.equals(b.instant)) {
                        System.out.println(a.transactionId + " & " +
                                b.transactionId);
                    }
                }
            }

            System.out.println("\nDisplay-Zone Conversion:");

            for (Transaction t : transactions) {
                ZonedDateTime converted = t.instant.atZone(displayZone);

                System.out.println(t.transactionId + " : " +
                        converted.format(localFormat));
            }

            System.out.println("\n========================================");

        } catch (DateTimeException e) {
            System.out.println("Invalid date, time, or zone: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Enter valid numeric input.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}