import java.util.*;
import java.util.function.*;

public class DeliveryAssignment {

    /*
     * Calculates delivery charges and prioritizes express deliveries.
     * Free delivery is applied only when both distance and package-weight
     * conditions are satisfied.
     */

    static class Delivery {
        String id, destination, priority;
        double distance, weight, baseCharge;

        Delivery(String id, String destination, double distance,
                 double weight, String priority, double baseCharge) {
            this.id = id;
            this.destination = destination;
            this.distance = distance;
            this.weight = weight;
            this.priority = priority;
            this.baseCharge = baseCharge;
        }
    }

    public static void main(String[] args) {

        List<Delivery> deliveries = Arrays.asList(
            new Delivery("D101", "Chennai", 20, 6, "STANDARD", 120),
            new Delivery("D102", "Coimbatore", 12, 4, "EXPRESS", 120),
            new Delivery("D103", "Madurai", 8, 3, "STANDARD", 100),
            new Delivery("D104", "Salem", 5, 2, "EXPRESS", 150)
        );

        // Validate delivery details.
        deliveries.forEach(d -> {
            if (d.distance <= 0 || d.weight < 0 || d.baseCharge < 0) {
                throw new IllegalArgumentException("Invalid delivery: " + d.id);
            }
        });

        Predicate<Delivery> isExpress =
            d -> d.priority.equalsIgnoreCase("EXPRESS");

        // Both conditions must be true for free delivery.
        Predicate<Delivery> freeDelivery =
            d -> d.distance < 10 && d.weight < 5;

        Function<Delivery, Double> finalCharge = d -> {
            if (freeDelivery.test(d)) return 0.0;
            return isExpress.test(d) ? d.baseCharge * 1.5 : d.baseCharge;
        };

        // Express deliveries first, then shortest distance.
        Comparator<Delivery> priorityComparator =
            Comparator.comparing((Delivery d) -> !isExpress.test(d))
                      .thenComparingDouble(d -> d.distance);

        // Copy before sorting to preserve the original list.
        List<Delivery> sorted = new ArrayList<>(deliveries);
        sorted.sort(priorityComparator);

        // Generate a unique dispatch reference.
        Supplier<String> dispatchReference =
            () -> "DSP-" + UUID.randomUUID().toString()
                    .substring(0, 8).toUpperCase();

        System.out.println("========== DELIVERY REPORT ==========");

        sorted.forEach(d -> {
            String charge = freeDelivery.test(d)
                    ? "FREE"
                    : String.format("%.2f", finalCharge.apply(d));

            System.out.println(d.id + " - " + d.priority +
                    " - " + d.distance + " KM - " + charge);
        });

        System.out.println("\nDispatch Reference: " + dispatchReference.get());
    }
}