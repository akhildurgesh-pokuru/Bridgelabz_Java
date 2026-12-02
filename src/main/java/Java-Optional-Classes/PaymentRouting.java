import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;

public class PaymentRouting {

    /*
     * Resolves a valid payment instrument and selects a compatible provider.
     * It tries primary, secondary, and wallet instruments in order, then
     * reports successful and failed payment transactions.
     */

    static class Instrument {
        String id, type;
        BigDecimal balance;
        LocalDate expiry;
        boolean verified;

        Instrument(String id, String type, double balance,
                   LocalDate expiry, boolean verified) {
            this.id = id;
            this.type = type;
            this.balance = BigDecimal.valueOf(balance);
            this.expiry = expiry;
            this.verified = verified;
        }

        boolean valid(BigDecimal amount, LocalDate today) {
            return verified &&
                !expiry.isBefore(today) &&
                balance.compareTo(amount) >= 0;
        }
    }

    static class Customer {
        String id, name;
        Optional<Instrument> primary, secondary, wallet;

        Customer(String id, String name, Instrument primary,
                 Instrument secondary, Instrument wallet) {
            this.id = id;
            this.name = name;
            this.primary = Optional.ofNullable(primary);
            this.secondary = Optional.ofNullable(secondary);
            this.wallet = Optional.ofNullable(wallet);
        }
    }

    static class Provider {
        String id, name;
        Set<String> supportedTypes;
        BigDecimal limit;
        boolean active;
        double successRate;

        Provider(String id, String name, Set<String> types,
                 double limit, boolean active, double successRate) {
            this.id = id;
            this.name = name;
            this.supportedTypes = types;
            this.limit = BigDecimal.valueOf(limit);
            this.active = active;
            this.successRate = successRate;
        }
    }

    static class PaymentResult {
        String transactionId, customer, status, reason, instrument, provider;
        BigDecimal amount;

        PaymentResult(String id, String customer, String status,
                      String reason, String instrument, String provider,
                      BigDecimal amount) {
            this.transactionId = id;
            this.customer = customer;
            this.status = status;
            this.reason = reason;
            this.instrument = instrument;
            this.provider = provider;
            this.amount = amount;
        }
    }

    static Optional<Instrument> resolveInstrument(Customer c,
                                                    BigDecimal amount,
                                                    LocalDate today) {
        // Each fallback is evaluated only if the previous option is unusable.
        return c.primary.filter(i -> i.valid(amount, today))
            .orElseGet(() -> c.secondary
                .filter(i -> i.valid(amount, today))
                .orElseGet(() -> c.wallet
                    .filter(i -> i.valid(amount, today))
                    .orElse(null)))
            == null
            ? Optional.empty()
            : Optional.of(
                c.primary.filter(i -> i.valid(amount, today))
                    .orElseGet(() -> c.secondary
                        .filter(i -> i.valid(amount, today))
                        .orElseGet(() -> c.wallet
                            .filter(i -> i.valid(amount, today)).get()))
            );
    }

    public static void main(String[] args) {

        LocalDate today = LocalDate.of(2026, 12, 2);

        Instrument card101 = new Instrument(
            "Card101", "CARD", 50000,
            LocalDate.of(2026, 1, 1), true);

        Instrument card102 = new Instrument(
            "Card102", "CARD", 50000,
            LocalDate.of(2027, 12, 1), true);

        Instrument card201 = new Instrument(
            "Card201", "CARD", 2000,
            LocalDate.of(2027, 12, 1), true);

        Instrument wallet201 = new Instrument(
            "Wallet201", "WALLET", 10000,
            LocalDate.of(2030, 1, 1), true);

        List<Customer> customers = Arrays.asList(
            new Customer("C101", "Rahul", card101, card102, null),
            new Customer("C102", "Priya", card201, null, wallet201),
            new Customer("C103", "Arjun", null, null, null)
        );

        List<Provider> providers = Arrays.asList(
            new Provider("PG101", "PayFast",
                new HashSet<>(Arrays.asList("CARD", "WALLET")),
                20000, true, 95),
            new Provider("PG102", "SecurePay",
                new HashSet<>(Arrays.asList("CARD")),
                10000, true, 98),
            new Provider("PG103", "QuickMoney",
                new HashSet<>(Arrays.asList("CARD", "WALLET")),
                50000, false, 99)
        );

        Map<String, BigDecimal> requests = new LinkedHashMap<>();
        requests.put("T101", BigDecimal.valueOf(15000));
        requests.put("T102", BigDecimal.valueOf(5000));
        requests.put("T103", BigDecimal.valueOf(2000));

        List<PaymentResult> results = new ArrayList<>();
        Set<String> processedIds = new HashSet<>();

        for (Map.Entry<String, BigDecimal> entry : requests.entrySet()) {

            String transactionId = entry.getKey();
            BigDecimal amount = entry.getValue();

            if (!processedIds.add(transactionId)) {
                System.out.println("Duplicate transaction: " + transactionId);
                continue;
            }

            Customer customer = customers.stream()
                .filter(c -> c.id.equals(
                    transactionId.equals("T101") ? "C101" :
                    transactionId.equals("T102") ? "C102" : "C103"))
                .findFirst().orElse(null);

            if (customer == null || amount.signum() <= 0) {
                continue;
            }

            Optional<Instrument> instrument =
                resolveInstrument(customer, amount, today);

            if (!instrument.isPresent()) {
                results.add(new PaymentResult(
                    transactionId, customer.name, "FAILED",
                    "No valid payment instrument found",
                    "NONE", "NONE", amount));
                continue;
            }

            Instrument selected = instrument.get();

            Optional<Provider> provider = providers.stream()
                .filter(p -> p.active)
                .filter(p -> p.supportedTypes.contains(selected.type))
                .filter(p -> p.limit.compareTo(amount) >= 0)
                .sorted(Comparator.comparingDouble(
                    (Provider p) -> p.successRate).reversed())
                .findFirst();

            if (!provider.isPresent()) {
                results.add(new PaymentResult(
                    transactionId, customer.name, "FAILED",
                    "No compatible provider available",
                    selected.id, "NONE", amount));
                continue;
            }

            // A successful payment is recorded once; no retry is performed.
            selected.balance = selected.balance.subtract(amount);

            results.add(new PaymentResult(
                transactionId, customer.name, "SUCCESS", "Payment completed",
                selected.id, provider.get().name, amount));
        }

        System.out.println("========== PAYMENT ROUTING REPORT ==========");

        results.forEach(r -> {
            System.out.println("\nTransaction: " + r.transactionId);
            System.out.println("Customer: " + r.customer);
            System.out.println("Instrument: " + r.instrument);
            System.out.println("Provider: " + r.provider);
            System.out.println("Amount: " + r.amount);
            System.out.println("Status: " + r.status);
            System.out.println("Reason: " + r.reason);
        });

        long successful = results.stream()
            .filter(r -> r.status.equals("SUCCESS")).count();

        long failed = results.stream()
            .filter(r -> r.status.equals("FAILED")).count();

        BigDecimal total = results.stream()
            .filter(r -> r.status.equals("SUCCESS"))
            .map(r -> r.amount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("\n========== SUMMARY ==========");
        System.out.println("Total Transactions: " + results.size());
        System.out.println("Successful: " + successful);
        System.out.println("Failed: " + failed);
        System.out.println("Successful Transaction Value: " + total);
    }
}