import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class LoanUnderwriting {

    /*
     * Evaluates loan applications through eligibility, financial risk,
     * loan amount, interest rate, and approval stages.
     * Each stage uses a separate functional interface or function.
     */

    static class LoanApplication {
        String id, customerId, employmentType;
        BigDecimal income, emi, requestedAmount;
        int creditScore, employmentMonths, defaults, tenure;

        LoanApplication(String id, String customerId, double income,
                double emi, double requested, int score, String employment,
                int months, int defaults, int tenure) {
            this.id = id;
            this.customerId = customerId;
            this.income = BigDecimal.valueOf(income);
            this.emi = BigDecimal.valueOf(emi);
            this.requestedAmount = BigDecimal.valueOf(requested);
            this.creditScore = score;
            this.employmentType = employment;
            this.employmentMonths = months;
            this.defaults = defaults;
            this.tenure = tenure;
        }
    }

    static class Decision {
        LoanApplication application;
        boolean eligible;
        double dti, sanctioned, interest;
        String status;

        Decision(LoanApplication a) {
            application = a;
        }
    }

    @FunctionalInterface
    interface LoanEligibility {
        boolean check(LoanApplication application);
    }

    public static void main(String[] args) {

        List<LoanApplication> applications = Arrays.asList(
            new LoanApplication("L101", "C501", 80000, 20000,
                    900000, 780, "SALARIED", 36, 0, 12),
            new LoanApplication("L102", "C502", 50000, 26000,
                    600000, 720, "SALARIED", 24, 0, 12),
            new LoanApplication("L103", "C503", 20000, 5000,
                    300000, 590, "SELF", 8, 2, 12)
        );

        Set<String> ids = new HashSet<>();

        applications.forEach(a -> {
            if (!ids.add(a.id)) {
                throw new IllegalArgumentException("Duplicate application ID.");
            }
            if (a.income.signum() <= 0 || a.emi.signum() < 0 ||
                a.requestedAmount.signum() <= 0 || a.tenure <= 0) {
                throw new IllegalArgumentException("Invalid loan details.");
            }
        });

        LoanEligibility eligibility = a ->
            a.income.compareTo(BigDecimal.valueOf(25000)) >= 0 &&
            a.creditScore >= 650 &&
            a.employmentMonths >= 12 &&
            a.defaults <= 1;

        ToDoubleFunction<LoanApplication> dtiCalculator =
            a -> a.emi.doubleValue() / a.income.doubleValue() * 100;

        Predicate<LoanApplication> highDti =
            a -> dtiCalculator.applyAsDouble(a) > 40;

        BiFunction<LoanApplication, Double, Double> maxLoan = (a, dti) -> {
            int multiplier;

            if (a.creditScore >= 750) multiplier = 5;
            else if (a.creditScore >= 700) multiplier = 4;
            else multiplier = 3;

            BigDecimal calculated = a.income
                .multiply(BigDecimal.valueOf(multiplier))
                .subtract(a.emi.multiply(BigDecimal.valueOf(a.tenure)));

            return Math.max(0, Math.min(
                a.requestedAmount.doubleValue(),
                calculated.doubleValue()));
        };

        Function<LoanApplication, Double> interestRate = a -> {
            double rate;

            if (a.creditScore >= 800) rate = 8;
            else if (a.creditScore >= 750) rate = 9;
            else if (a.creditScore >= 700) rate = 11;
            else rate = 13;

            if (dtiCalculator.applyAsDouble(a) > 40) rate += 2;
            return rate;
        };

        UnaryOperator<Decision> finalPolicy = d -> {
            if (!d.eligible) d.status = "REJECTED";
            else if (d.dti > 40) d.status = "MANUAL REVIEW";
            else if (d.sanctioned > 0) d.status = "APPROVED";
            else d.status = "REJECTED";

            return d;
        };

        List<Decision> decisions = applications.stream().map(a -> {
            Decision d = new Decision(a);
            d.eligible = eligibility.check(a);

            // Rejected applications do not enter the sanctioning stage.
            if (d.eligible) {
                d.dti = dtiCalculator.applyAsDouble(a);
                d.sanctioned = maxLoan.apply(a, d.dti);
                d.interest = interestRate.apply(a);
            }

            return finalPolicy.apply(d);
        }).collect(Collectors.toList());

        System.out.println("========== LOAN UNDERWRITING REPORT ==========");

        decisions.forEach(d -> {
            System.out.println("\nApplication ID: " + d.application.id);
            System.out.println("Customer ID: " + d.application.customerId);

            if (d.eligible) {
                System.out.printf("DTI: %.2f%%%n", d.dti);
                System.out.println("Credit Score: " + d.application.creditScore);
                System.out.printf("Sanctioned Amount: %.2f%n", d.sanctioned);
                System.out.printf("Interest Rate: %.2f%%%n", d.interest);
            }

            System.out.println("Decision: " + d.status);
        });

        Map<String, Long> summary = decisions.stream()
            .collect(Collectors.groupingBy(d -> d.status, Collectors.counting()));

        System.out.println("\n========== PORTFOLIO SUMMARY ==========");
        System.out.println("Total Applications: " + decisions.size());
        System.out.println("Approved: " + summary.getOrDefault("APPROVED", 0L));
        System.out.println("Rejected: " + summary.getOrDefault("REJECTED", 0L));
        System.out.println("Manual Review: " + summary.getOrDefault("MANUAL REVIEW", 0L));
    }
}