import java.util.*;
import java.util.function.*;

public class NetworkBandwidthPolicy {

    /*
     * Allocates subscriber bandwidth based on plan limits and congestion.
     * Functional interfaces calculate available bandwidth, apply limits,
     * and identify subscribers exceeding their allocation.
     */

    static class Subscriber {
        String id, plan;
        double requested, currentUsage, congestion;
        int priority;

        Subscriber(String id, String plan, double requested,
                    double usage, double congestion, int priority) {
            this.id = id;
            this.plan = plan;
            this.requested = requested;
            this.currentUsage = usage;
            this.congestion = congestion;
            this.priority = priority;
        }
    }

    @FunctionalInterface
    interface BandwidthPolicy {
        double allocate(Subscriber subscriber);
    }

    public static void main(String[] args) {

        List<Subscriber> subscribers = Arrays.asList(
            new Subscriber("S101", "PREMIUM", 80, 50, 40, 2),
            new Subscriber("S105", "BASIC", 25, 18, 50, 1),
            new Subscriber("S108", "ENTERPRISE", 400, 100, 75, 3)
        );

        // Calculate the bandwidth remaining after congestion reduction.
        BiFunction<Double, Double, Double> availableBandwidth =
            (requested, congestion) -> {
                if (congestion < 30) return requested;
                if (congestion <= 60) return requested * 0.80;
                return requested * 0.50;
            };

        // Plan maximum bandwidth.
        Function<Subscriber, Double> planLimit = s -> {
            switch (s.plan.toUpperCase()) {
                case "BASIC": return 20.0;
                case "PREMIUM": return 100.0;
                case "ENTERPRISE": return 500.0;
                default: throw new IllegalArgumentException("Unknown plan.");
            }
        };

        BinaryOperator<Double> minimum = Math::min;

        BandwidthPolicy policy = s -> {
            double available =
                availableBandwidth.apply(s.requested, s.congestion);

            // Enterprise gets priority during severe congestion.
            if (s.congestion > 60 && s.plan.equals("ENTERPRISE")) {
                available = Math.min(s.requested * 0.75, planLimit.apply(s));
            }

            return Math.max(0,
                minimum.apply(
                    minimum.apply(s.requested, planLimit.apply(s)),
                    available
                ));
        };

        Predicate<Subscriber> exceedsAllocated =
            s -> s.currentUsage > policy.allocate(s);

        System.out.println("========== BANDWIDTH REPORT ==========");

        subscribers.forEach(s -> {
            if (s.requested <= 0 || s.congestion < 0 ||
                s.congestion > 100 || s.currentUsage < 0) {
                throw new IllegalArgumentException("Invalid subscriber data.");
            }

            double allocated = policy.allocate(s);

            System.out.println("\nSubscriber: " + s.id);
            System.out.println("Plan: " + s.plan);
            System.out.println("Requested: " + s.requested + " Mbps");
            System.out.println("Allocated: " + allocated + " Mbps");
            System.out.println("Status: " +
                    (exceedsAllocated.test(s) ? "EXCEEDS LIMIT" : "WITHIN LIMIT"));
        });
    }
}