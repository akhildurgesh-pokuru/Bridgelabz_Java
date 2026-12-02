import java.util.*;
import java.util.function.*;

public class HospitalEligibility {

    /*
     * Checks hospital appointment eligibility and affordability separately.
     * Critical patients are always eligible, while other patients follow
     * insurance and age rules before their payable fee is calculated.
     */

    static class Patient {
        String id, name, priority;
        int age;
        boolean insured;
        double fee, budget;

        Patient(String id, String name, int age, String priority,
                boolean insured, double fee, double budget) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.priority = priority;
            this.insured = insured;
            this.fee = fee;
            this.budget = budget;
        }
    }

    @FunctionalInterface
    interface EligibilityChecker {
        boolean check(Patient patient);
    }

    public static void main(String[] args) {

        List<Patient> patients = Arrays.asList(
            new Patient("P101", "Arjun", 25, "CRITICAL", false, 1000, 1200),
            new Patient("P102", "Rahul", 30, "HIGH", true, 2000, 1500),
            new Patient("P103", "Sneha", 22, "NORMAL", true, 2000, 1500),
            new Patient("P104", "Meera", 16, "NORMAL", true, 1000, 1500),
            new Patient("P105", "Kiran", 35, "HIGH", true, 2000, 500)
        );

        // Validate patient information.
        patients.forEach(p -> {
            if (p.age < 0 || p.fee <= 0 || p.budget < 0) {
                throw new IllegalArgumentException("Invalid patient data: " + p.id);
            }
        });

        // Custom functional interface for eligibility rules.
        EligibilityChecker eligibility = p ->
            p.priority.equalsIgnoreCase("CRITICAL") ||
            (p.priority.equalsIgnoreCase("HIGH") && p.insured) ||
            (p.priority.equalsIgnoreCase("NORMAL") && p.age > 18 && p.insured);

        // Insured patients get a 40% discount.
        Function<Patient, Double> payableAmount =
            p -> p.insured ? p.fee * 0.60 : p.fee;

        // Check affordability independently.
        BiPredicate<Patient, Double> canAfford =
            (p, amount) -> p.budget >= amount;

        System.out.println("========== HOSPITAL ELIGIBILITY ==========");

        patients.forEach(p -> {
            if (!eligibility.check(p)) {
                System.out.println(p.id + " - " + p.name +
                        " - REJECTED - Not eligible");
                return;
            }

            double amount = payableAmount.apply(p);

            if (canAfford.test(p, amount)) {
                System.out.println(p.id + " - " + p.name +
                        " - ELIGIBLE - Payable: " + amount);
            } else {
                System.out.println(p.id + " - " + p.name +
                        " - REJECTED - Reason: Insufficient Budget");
            }
        });
    }
}