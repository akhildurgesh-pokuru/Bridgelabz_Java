import java.util.*;
import java.util.stream.*;

public class HotelBooking {

    /*
     * Searches for a customer's preferred hotel before searching alternatives.
     * Optional and orElseGet implement lazy fallback, while sorting chooses
     * the highest-rated hotel and then the cheaper hotel.
     */

    static class Hotel {
        String id, name, city, roomType;
        double price, rating;
        int rooms;

        Hotel(String id, String name, String city, String roomType,
              double price, int rooms, double rating) {
            this.id = id;
            this.name = name;
            this.city = city;
            this.roomType = roomType;
            this.price = price;
            this.rooms = rooms;
            this.rating = rating;
        }
    }

    static class Request {
        String preferredId, city, roomType;
        double budget, minimumRating;

        Request(String preferredId, String city, double budget,
                double minimumRating, String roomType) {
            this.preferredId = preferredId;
            this.city = city;
            this.budget = budget;
            this.minimumRating = minimumRating;
            this.roomType = roomType;
        }
    }

    static Optional<Hotel> suitable(Hotel h, Request r) {
        return Optional.ofNullable(h)
            .filter(x -> x.city.equalsIgnoreCase(r.city))
            .filter(x -> x.price <= r.budget)
            .filter(x -> x.rating >= r.minimumRating)
            .filter(x -> x.roomType.equalsIgnoreCase(r.roomType))
            .filter(x -> x.rooms > 0);
    }

    public static void main(String[] args) {

        List<Hotel> hotels = Arrays.asList(
            new Hotel("H101", "Grand Palace", "Chennai", "DELUXE", 6000, 0, 4.8),
            new Hotel("H102", "Royal Stay", "Chennai", "DELUXE", 4500, 5, 4.5),
            new Hotel("H103", "Comfort Inn", "Chennai", "DELUXE", 4000, 3, 4.5),
            new Hotel("H104", "Sea View", "Mumbai", "DELUXE", 3500, 8, 4.9)
        );

        Request request = new Request(
            "H101", "Chennai", 5000, 4.0, "DELUXE");

        Optional<Hotel> preferred = hotels.stream()
            .filter(h -> h.id.equals(request.preferredId))
            .findFirst()
            .flatMap(h -> suitable(h, request));

        // Java 8 lazy fallback: alternatives are searched only if needed.
        Optional<Hotel> recommendation = preferred.orElseGet(() ->
            hotels.stream()
                .filter(h -> !h.id.equals(request.preferredId))
                .map(h -> suitable(h, request))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .sorted(Comparator.comparingDouble((Hotel h) -> h.rating)
                    .reversed()
                    .thenComparingDouble(h -> h.price))
                .findFirst()
                .orElse(null)
        );

        System.out.println("========== HOTEL RECOMMENDATION ==========");

        if (preferred.isPresent()) {
            System.out.println("Preferred Hotel: " + preferred.get().name);
            System.out.println("Status: AVAILABLE");
        } else {
            System.out.println("Preferred Hotel: " + request.preferredId);
            System.out.println("Status: UNAVAILABLE OR UNSUITABLE");
            System.out.println("Searching for alternatives...");
        }

        if (recommendation.isPresent()) {
            Hotel h = recommendation.get();

            System.out.println("\nRecommended Hotel: " + h.name);
            System.out.println("City: " + h.city);
            System.out.println("Room Type: " + h.roomType);
            System.out.println("Price: " + h.price);
            System.out.println("Rating: " + h.rating);
            System.out.println("Available Rooms: " + h.rooms);
        } else {
            System.out.println("No suitable hotel found.");
        }
    }
}