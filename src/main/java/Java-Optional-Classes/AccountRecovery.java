import java.util.*;
import java.util.regex.Pattern;

public class AccountRecovery {

    /*
     * Searches customer accounts using a registered mobile number.
     * Optional represents a missing account, while filter and ifPresent
     * safely handle active accounts without null checks.
     */

    static class Account {
        String id, name, mobile, type, status;
        double balance;

        Account(String id, String name, String mobile,
                String type, double balance, String status) {
            this.id = id;
            this.name = name;
            this.mobile = mobile;
            this.type = type;
            this.balance = balance;
            this.status = status;
        }
    }

    static class AccountRepository {
        List<Account> accounts;

        AccountRepository(List<Account> accounts) {
            this.accounts = accounts;
        }

        Optional<Account> findByMobileNumber(String mobile) {
            return accounts.stream()
                .filter(a -> a.mobile.equals(mobile))
                .findFirst();
        }
    }

    public static void main(String[] args) {

        List<Account> accounts = Arrays.asList(
            new Account("A101", "Rahul", "9876543210", "SAVINGS", 50000, "ACTIVE"),
            new Account("A102", "Priya", "9876543211", "CURRENT", 75000, "INACTIVE"),
            new Account("A103", "Arjun", "9876543212", "SAVINGS", 25000, "ACTIVE")
        );

        AccountRepository repository = new AccountRepository(accounts);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter mobile number: ");
        String mobile = sc.nextLine();

        if (!Pattern.matches("\\d{10}", mobile)) {
            System.out.println("Mobile number must contain exactly 10 digits.");
            sc.close();
            return;
        }

        Optional<Account> account = repository.findByMobileNumber(mobile);

        System.out.println("\n========== ACCOUNT SEARCH ==========");
        System.out.println("Mobile: " + mobile);

        if (account.isPresent()) {
            Account found = account.get();

            System.out.println("Account Found: YES");
            System.out.println("Customer: " + found.name);
            System.out.println("Account ID: " + found.id);
            System.out.println("Status: " + found.status);

            if (found.status.equals("ACTIVE")) {
                // Only active accounts are valid for transactions.
                account.filter(a -> a.status.equals("ACTIVE"))
                    .ifPresent(a -> System.out.println("Balance: " + a.balance));
            } else {
                System.out.println("Account is not available for transactions.");
            }

        } else {
            System.out.println("Account Found: NO");
            System.out.println("Message: Account not found.");

            // orElseGet creates the fallback only when the account is absent.
            String guestResponse = account.map(a -> "Existing account")
                .orElseGet(() -> "Temporary guest session created");

            System.out.println("Guest Response: " + guestResponse);
        }

        sc.close();
    }
}