import java.util.*;
import java.util.function.*;

public class BankTransactionRisk {

    /*
     * Identifies suspicious bank transactions and classifies their risk.
     * Predicate checks suspicious activity, Function assigns a risk level,
     * and Consumer prints the suspicious transaction details.
     */

    static class Transaction {
        String id, holder, type;
        double amount, balance;

        Transaction(String id, String holder, double amount,
                    String type, double balance) {
            this.id = id;
            this.holder = holder;
            this.amount = amount;
            this.type = type;
            this.balance = balance;
        }
    }

    public static void main(String[] args) {
        List<Transaction> transactions = Arrays.asList(
            new Transaction("T101", "Rahul", 5000, "DEBIT", 20000),
            new Transaction("T102", "Priya", 65000, "DEBIT", 100000),
            new Transaction("T103", "Arjun", 12000, "CREDIT", 50000),
            new Transaction("T104", "Sneha", 30000, "DEBIT", 25000),
            new Transaction("T105", "Kiran", 8000, "CREDIT", 10000),
            new Transaction("T106", "Aman", 55000, "CREDIT", 90000),
            new Transaction("T107", "Meera", 15000, "DEBIT", 10000),
            new Transaction("T108", "Ravi", 4000, "DEBIT", 30000),
            new Transaction("T109", "Anu", 9000, "CREDIT", 20000),
            new Transaction("T110", "Dev", 70000, "DEBIT", 80000)
        );

        Set<String> ids = new HashSet<>();

        for (Transaction t : transactions) {
            if (!ids.add(t.id)) {
                throw new IllegalArgumentException("Duplicate transaction ID");
            }
            if (t.amount <= 0 || t.balance < 0) {
                throw new IllegalArgumentException("Invalid transaction values");
            }
        }

        // Rule 1: Amount exceeds 50,000.
        // Rule 2: Amount exceeds 80% of account balance.
        // Rule 3: Debit would make the account balance negative.
        Predicate<Transaction> suspicious = t ->
            t.amount > 50000 ||
            t.amount > 0.80 * t.balance ||
            (t.type.equalsIgnoreCase("DEBIT") && t.amount > t.balance);

        // Convert transaction amount into a risk category.
        Function<Transaction, String> riskLevel = t -> {
            if (t.amount < 10000) return "LOW";
            if (t.amount <= 50000) return "MEDIUM";
            return "HIGH";
        };

        // Print suspicious transaction details.
        Consumer<Transaction> printAlert = t -> {
            System.out.println("\nTransaction ID: " + t.id);
            System.out.println("Holder: " + t.holder);
            System.out.println("Amount: " + t.amount);
            System.out.println("Risk Level: " + riskLevel.apply(t));
            System.out.println("Status: SUSPICIOUS");
        };

        System.out.println("========== SUSPICIOUS TRANSACTIONS ==========");

        transactions.stream()
            .filter(suspicious)
            .forEach(printAlert);
    }
}