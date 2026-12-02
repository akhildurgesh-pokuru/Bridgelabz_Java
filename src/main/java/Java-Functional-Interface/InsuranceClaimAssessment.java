import java.util.*;
import java.util.function.*;

public class InsuranceClaimAssessment {

    /*
     * Calculates insurance claim risk using independent risk factors.
     * BinaryOperator combines risk points, and andThen converts the
     * calculated score into a risk category.
     */

    static class Claim {
        String id, policyId, category;
        double amount, insuredValue;
        int policyAge, previousClaims;
        boolean documentsVerified;

        Claim(String id, String policyId, double amount, int policyAge,
              int previousClaims, boolean verified,
              String category, double insuredValue) {
            this.id = id;
            this.policyId = policyId;
            this.amount = amount;
            this.policyAge = policyAge;
            this.previousClaims = previousClaims;
            this.documentsVerified = verified;
            this.category = category;
            this.insuredValue = insuredValue;
        }
    }

    @FunctionalInterface
    interface ClaimEvaluator {
        int evaluate(Claim claim);
    }

    public static void main(String[] args) {

        List<Claim> claims = Arrays.asList(
            new Claim("C101", "P101", 600000, 2, 4, false, "HEALTH", 700000),
            new Claim("C102", "P102", 200000, 12, 1, true, "VEHICLE", 500000),
            new Claim("C105", "P105", 550000, 2, 4, true, "HEALTH", 600000)
        );

        Set<String> ids = new HashSet<>();

        claims.forEach(c -> {
            if (!ids.add(c.id)) {
                throw new IllegalArgumentException("Duplicate claim ID: " + c.id);
            }
            if (c.amount <= 0 || c.insuredValue <= 0 ||
                c.policyAge < 0 || c.previousClaims < 0) {
                throw new IllegalArgumentException("Invalid claim data.");
            }
        });

        // Each risk factor is calculated independently.
        Function<Claim, Integer> amountRisk =
            c -> c.amount > 500000 ? 30 : 0;

        Function<Claim, Integer> policyAgeRisk =
            c -> c.policyAge < 3 ? 25 : 0;

        Function<Claim, Integer> frequencyRisk =
            c -> c.previousClaims > 3 ? 20 : 0;

        Function<Claim, Integer> documentRisk =
            c -> !c.documentsVerified ? 35 : 0;

        Function<Claim, Integer> insuredValueRisk =
            c -> c.amount > 0.80 * c.insuredValue ? 25 : 0;

        BinaryOperator<Integer> addRisk = Integer::sum;

        ClaimEvaluator evaluator = c -> {
            int score = 0;
            score = addRisk.apply(score, amountRisk.apply(c));
            score = addRisk.apply(score, policyAgeRisk.apply(c));
            score = addRisk.apply(score, frequencyRisk.apply(c));
            score = addRisk.apply(score, documentRisk.apply(c));
            score = addRisk.apply(score, insuredValueRisk.apply(c));
            return Math.min(score, 100);
        };

        // andThen converts a score into its category.
        Function<Claim, String> classification =
            ((Function<Claim, Integer>) evaluator::evaluate)
                .andThen(score -> {
                    if (score <= 30) return "LOW RISK";
                    if (score <= 60) return "MEDIUM RISK";
                    return "HIGH RISK";
                });

        System.out.println("========== CLAIM ASSESSMENT ==========");

        claims.forEach(c -> {
            int score = evaluator.evaluate(c);
            String category = classification.apply(c);

            System.out.println("\nClaim ID: " + c.id);
            System.out.println("Risk Score: " + score);
            System.out.println("Classification: " + category);

            if (category.equals("HIGH RISK")) {
                System.out.println("Action: Send for detailed investigation.");
            }
        });
    }
}