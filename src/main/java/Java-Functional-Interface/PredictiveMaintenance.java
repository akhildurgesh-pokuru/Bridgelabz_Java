import java.time.*;
import java.util.*;
import java.util.function.*;

public class PredictiveMaintenance {

    /*
     * Calculates machine health from temperature, vibration, usage,
     * load, and failure history, then recommends maintenance priority.
     */

    static class Machine {
        String id;
        double temperature, vibration, load;
        int operatingHours, failures;
        LocalDate lastMaintenance;

        Machine(String id, double temperature, double vibration,
                int operatingHours, LocalDate lastMaintenance,
                double load, int failures) {
            this.id = id;
            this.temperature = temperature;
            this.vibration = vibration;
            this.operatingHours = operatingHours;
            this.lastMaintenance = lastMaintenance;
            this.load = load;
            this.failures = failures;
        }
    }

    @FunctionalInterface
    interface MaintenanceStrategy {
        String recommend(Machine machine);
    }

    public static void main(String[] args) {

        List<Machine> machines = Arrays.asList(
            new Machine("M101", 75, 5, 3000,
                    LocalDate.of(2026, 10, 1), 80, 1),
            new Machine("M102", 85, 6, 4500,
                    LocalDate.of(2026, 9, 1), 85, 2),
            new Machine("M104", 95, 8, 6000,
                    LocalDate.of(2026, 8, 1), 95, 4)
        );

        // Primitive-specialized interface returns a double without boxing.
        ToDoubleFunction<Machine> healthScore = m -> {
            double score = 100;

            if (m.temperature > 80) score -= 20;
            if (m.vibration > 7.0) score -= 25;
            if (m.operatingHours > 5000) score -= 15;
            if (m.load > 90) score -= 20;
            if (m.failures > 2) score -= 20;

            return Math.max(0, score);
        };

        IntPredicate emergency = score -> score < 50;

        Function<Machine, String> recommendation = m -> {
            int score = (int) healthScore.applyAsDouble(m);

            if (score > 75) return "NORMAL";
            if (score >= 50) return "SCHEDULED MAINTENANCE";
            return "IMMEDIATE MAINTENANCE";
        };

        MaintenanceStrategy strategy = m ->
            recommendation.apply(m);

        machines.forEach(m -> {
            if (m.temperature < 0 || m.vibration < 0 ||
                m.operatingHours < 0 || m.load < 0 || m.failures < 0 ||
                m.lastMaintenance.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("Invalid machine data: " + m.id);
            }
        });

        // Sort machines from lowest health score to highest.
        List<Machine> sorted = new ArrayList<>(machines);
        sorted.sort(Comparator.comparingDouble(healthScore));

        System.out.println("========== MAINTENANCE REPORT ==========");

        sorted.forEach(m -> {
            double score = healthScore.applyAsDouble(m);

            System.out.println("\nMachine: " + m.id);
            System.out.println("Health Score: " + score);
            System.out.println("Recommendation: " + strategy.recommend(m));
            System.out.println("Emergency: " +
                    emergency.test((int) score));
        });
    }
}