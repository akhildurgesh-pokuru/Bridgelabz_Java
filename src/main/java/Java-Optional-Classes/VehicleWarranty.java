import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class VehicleWarranty {

    /*
     * Checks vehicle warranty validity using purchase date, duration,
     * and odometer reading. OptionalLong represents the optional
     * numerical reading, while flatMap retrieves warranty information.
     */

    static class Warranty {
        int years;
        long maximumKm;
        String type;

        Warranty(int years, long maximumKm, String type) {
            this.years = years;
            this.maximumKm = maximumKm;
            this.type = type;
        }
    }

    static class Vehicle {
        String id, owner;
        LocalDate purchaseDate;
        OptionalLong odometer;
        Optional<Warranty> warranty;

        Vehicle(String id, String owner, LocalDate purchaseDate,
                long odometer, Warranty warranty) {
            this.id = id;
            this.owner = owner;
            this.purchaseDate = purchaseDate;
            this.odometer = OptionalLong.of(odometer);
            this.warranty = Optional.ofNullable(warranty);
        }
    }

    static class VehicleRepository {
        List<Vehicle> vehicles;

        VehicleRepository(List<Vehicle> vehicles) {
            this.vehicles = vehicles;
        }

        Optional<Vehicle> findByVehicleId(String id) {
            return vehicles.stream()
                .filter(v -> v.id.equals(id))
                .findFirst();
        }
    }

    public static void main(String[] args) {

        LocalDate evaluationDate = LocalDate.of(2026, 12, 2);

        List<Vehicle> vehicles = Arrays.asList(
            new Vehicle("V101", "Rahul",
                LocalDate.of(2024, 1, 10), 15000,
                new Warranty(3, 50000, "STANDARD")),
            new Vehicle("V102", "Priya",
                LocalDate.of(2021, 5, 20), 70000,
                new Warranty(3, 60000, "STANDARD")),
            new Vehicle("V103", "Arjun",
                LocalDate.of(2025, 3, 15), 8000, null),
            new Vehicle("V104", "Sneha",
                LocalDate.of(2025, 6, 1), 20000,
                new Warranty(2, 40000, "EXTENDED"))
        );

        VehicleRepository repo = new VehicleRepository(vehicles);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Vehicle ID: ");
        String id = sc.nextLine();

        Optional<Vehicle> result = repo.findByVehicleId(id);

        if (!result.isPresent()) {
            System.out.println("Vehicle not found.");
            sc.close();
            return;
        }

        Vehicle vehicle = result.get();

        if (vehicle.purchaseDate.isAfter(evaluationDate) ||
            (vehicle.odometer.isPresent() &&
             vehicle.odometer.getAsLong() < 0)) {
            System.out.println("Invalid vehicle details.");
            sc.close();
            return;
        }

        Optional<Warranty> warranty = result.flatMap(v -> v.warranty);

        if (!warranty.isPresent()) {
            System.out.println("Warranty Status: DETAILS UNAVAILABLE");
            sc.close();
            return;
        }

        Warranty w = warranty.get();

        if (w.years <= 0 || w.maximumKm < 0) {
            System.out.println("Invalid warranty details.");
            sc.close();
            return;
        }

        LocalDate expiry = vehicle.purchaseDate.plusYears(w.years);

        boolean coveredByDate =
            !evaluationDate.isAfter(expiry);

        boolean coveredByDistance =
            vehicle.odometer.isPresent() &&
            vehicle.odometer.getAsLong() <= w.maximumKm;

        // filter() retains vehicles that meet both coverage conditions.
        Optional<Vehicle> covered = result.filter(v ->
            coveredByDate && coveredByDistance);

        System.out.println("\n========== WARRANTY VALIDATION ==========");

        if (covered.isPresent()) {
            Period remaining = Period.between(evaluationDate, expiry);

            System.out.println("Vehicle: " + vehicle.id);
            System.out.println("Warranty Status: ACTIVE");
            System.out.println("Remaining Time: " +
                remaining.getYears() + " Years, " +
                remaining.getMonths() + " Months");
            System.out.println("Coverage: " +
                vehicle.odometer.getAsLong() + " / " + w.maximumKm + " KM");
        } else {
            System.out.println("Vehicle: " + vehicle.id);
            System.out.println("Warranty Status: EXPIRED");

            if (!coveredByDate) {
                System.out.println("Reason: Warranty duration exceeded.");
            } else {
                System.out.println("Reason: Maximum covered kilometres exceeded.");
            }
        }

        sc.close();
    }
}