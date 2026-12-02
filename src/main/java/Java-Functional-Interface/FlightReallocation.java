import java.time.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.*;
import java.util.stream.*;

public class FlightReallocation {

    /*
     * Reassigns passengers when their original flights are cancelled.
     * It prioritizes passengers, checks alternative flights, and allocates
     * seats without assigning the same passenger more than once.
     */

    static class Passenger {
        String id, originalFlight, source, destination, category;
        LocalDateTime departure, arrival;
        int bags, maxDelay;
        boolean connecting, cancelledWithinTwoHours;

        Passenger(String id, String originalFlight, String source,
                  String destination, String category, LocalDateTime departure,
                  LocalDateTime arrival, int bags, int maxDelay,
                  boolean connecting, boolean cancelledWithinTwoHours) {
            this.id = id;
            this.originalFlight = originalFlight;
            this.source = source;
            this.destination = destination;
            this.category = category;
            this.departure = departure;
            this.arrival = arrival;
            this.bags = bags;
            this.maxDelay = maxDelay;
            this.connecting = connecting;
            this.cancelledWithinTwoHours = cancelledWithinTwoHours;
        }
    }

    static class Flight {
        String id, source, destination, status;
        LocalDateTime departure, arrival;
        int seats, baggageCapacity;

        Flight(String id, String source, String destination,
               LocalDateTime departure, LocalDateTime arrival,
               int seats, int baggageCapacity, String status) {
            this.id = id;
            this.source = source;
            this.destination = destination;
            this.departure = departure;
            this.arrival = arrival;
            this.seats = seats;
            this.baggageCapacity = baggageCapacity;
            this.status = status;
        }
    }

    static class Reallocation {
        String passengerId, flightId, reference;

        Reallocation(String passengerId, String flightId, String reference) {
            this.passengerId = passengerId;
            this.flightId = flightId;
            this.reference = reference;
        }
    }

    @FunctionalInterface
    interface PassengerPriorityPolicy {
        int score(Passenger passenger);
    }

    @FunctionalInterface
    interface FlightMatcher {
        boolean matches(Passenger passenger, Flight flight);
    }

    public static void main(String[] args) {

        LocalDateTime now = LocalDateTime.of(2026, 12, 2, 8, 0);

        List<Passenger> passengers = Arrays.asList(
            new Passenger("P101", "AI201", "Chennai", "Delhi",
                "FIRST", now.plusHours(1), now.plusHours(3),
                2, 240, true, true),
            new Passenger("P105", "AI201", "Chennai", "Delhi",
                "BUSINESS", now.plusHours(1), now.plusHours(3),
                1, 180, false, false),
            new Passenger("P109", "AI201", "Chennai", "Delhi",
                "ECONOMY", now.plusHours(1), now.plusHours(3),
                3, 60, false, false)
        );

        List<Flight> flights = Arrays.asList(
            new Flight("AI305", "Chennai", "Delhi",
                now.plusHours(2), now.plusHours(4), 2, 5, "ACTIVE"),
            new Flight("AI310", "Chennai", "Delhi",
                now.plusHours(3), now.plusHours(5), 4, 8, "ACTIVE"),
            new Flight("AI201", "Chennai", "Delhi",
                now.plusHours(1), now.plusHours(3), 10, 10, "CANCELLED")
        );

        PassengerPriorityPolicy priority = p -> {
            int score;

            switch (p.category) {
                case "FIRST": score = 100; break;
                case "BUSINESS": score = 70; break;
                default: score = 40;
            }

            if (p.connecting) score += 30;
            if (p.cancelledWithinTwoHours) score += 20;

            return score;
        };

        Comparator<Passenger> priorityComparator =
            Comparator.comparingInt(priority::score).reversed();

        FlightMatcher matcher = (p, f) ->
            f.source.equalsIgnoreCase(p.source) &&
            f.destination.equalsIgnoreCase(p.destination) &&
            f.status.equalsIgnoreCase("ACTIVE") &&
            f.departure.isAfter(now) &&
            Duration.between(p.departure, f.departure).toMinutes() <= p.maxDelay &&
            !f.arrival.isAfter(p.arrival.plusMinutes(p.maxDelay));

        BiPredicate<Passenger, Flight> seatAndBagCheck =
            (p, f) -> f.seats > 0 && p.bags <= f.baggageCapacity;

        Function<Passenger, List<Flight>> alternatives = p ->
            flights.stream()
                .filter(f -> !f.id.equals(p.originalFlight))
                .filter(f -> matcher.matches(p, f))
                .filter(f -> seatAndBagCheck.test(p, f))
                .collect(Collectors.toList());

        // Earliest arrival, then earliest departure, then most seats.
        Comparator<Flight> bestFlight = Comparator
            .comparing((Flight f) -> f.arrival)
            .thenComparing(f -> f.departure)
            .thenComparing(Comparator.comparingInt((Flight f) -> f.seats).reversed());

        AtomicInteger referenceCounter = new AtomicInteger(1000);
        Supplier<String> reference =
            () -> "REAL-" + referenceCounter.incrementAndGet();

        Set<String> assignedPassengers = new HashSet<>();
        List<Reallocation> successful = new ArrayList<>();
        List<String> manual = new ArrayList<>();

        List<Passenger> ordered = new ArrayList<>(passengers);
        ordered.sort(priorityComparator);

        for (Passenger p : ordered) {

            if (!assignedPassengers.add(p.id)) {
                continue;
            }

            Optional<Flight> selected = alternatives.apply(p).stream()
                .min(bestFlight);

            if (selected.isPresent()) {
                Flight f = selected.get();

                // Seat update happens only after a suitable flight is selected.
                synchronized (f) {
                    if (f.seats > 0) {
                        f.seats--;
                        successful.add(
                            new Reallocation(p.id, f.id, reference.get()));
                    } else {
                        manual.add(p.id);
                    }
                }
            } else {
                manual.add(p.id);
            }
        }

        System.out.println("========== FLIGHT DISRUPTION REPORT ==========");

        successful.forEach(r -> {
            System.out.println("\nPassenger: " + r.passengerId);
            System.out.println("Alternative Flight: " + r.flightId);
            System.out.println("Reference: " + r.reference);
            System.out.println("Status: REALLOCATED");
        });

        manual.forEach(id -> {
            System.out.println("\nPassenger: " + id);
            System.out.println("Alternative Flight: NOT AVAILABLE");
            System.out.println("Status: MANUAL ASSISTANCE REQUIRED");
        });

        System.out.println("\n========== FLIGHT CAPACITY SUMMARY ==========");

        flights.stream()
            .filter(f -> !f.status.equals("CANCELLED"))
            .forEach(f -> {
                System.out.println("\nFlight: " + f.id);
                System.out.println("Remaining Seats: " + f.seats);
            });

        System.out.println("\nTotal Passengers: " + passengers.size());
        System.out.println("Successfully Reallocated: " + successful.size());
        System.out.println("Manual Assistance Required: " + manual.size());
    }
}