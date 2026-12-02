import java.util.*;
import java.util.stream.*;

public class SupplierContactResolution {

    /*
     * Selects an active supplier's primary contact whenever possible.
     * If the primary contact is missing or unavailable, flatMap and
     * orElseGet provide a secondary-contact fallback.
     */

    static class Contact {
        String id, name, phone, email;
        boolean available;

        Contact(String id, String name, String phone,
                String email, boolean available) {
            this.id = id;
            this.name = name;
            this.phone = phone;
            this.email = email;
            this.available = available;
        }
    }

    static class Supplier {
        String id, name, category, status;
        double rating;
        Optional<Contact> primary, secondary;

        Supplier(String id, String name, String category, String status,
                 Contact primary, Contact secondary, double rating) {
            this.id = id;
            this.name = name;
            this.category = category;
            this.status = status;
            this.primary = Optional.ofNullable(primary);
            this.secondary = Optional.ofNullable(secondary);
            this.rating = rating;
        }
    }

    static Optional<Contact> resolveContact(Supplier supplier) {
        return supplier.primary
            .filter(c -> c.available)
            .orElseGet(() ->
                supplier.secondary
                    .filter(c -> c.available)
                    .orElse(null)
            ) == null
            ? Optional.empty()
            : Optional.of(
                supplier.primary.filter(c -> c.available)
                    .orElseGet(() -> supplier.secondary
                        .filter(c -> c.available).get())
              );
    }

    public static void main(String[] args) {

        List<Supplier> suppliers = Arrays.asList(
            new Supplier("S101", "ABC Metals", "STEEL", "ACTIVE",
                new Contact("C1", "Rahul", "9876543210", "rahul@example.com", true),
                new Contact("C2", "Priya", "9876543211", "priya@example.com", true),
                4.5),
            new Supplier("S102", "Global Steel", "STEEL", "ACTIVE",
                new Contact("C3", "Arjun", "9876543212", "arjun@example.com", false),
                new Contact("C4", "Sneha", "9876543213", "sneha@example.com", true),
                4.8),
            new Supplier("S103", "Metro Metals", "STEEL", "INACTIVE",
                new Contact("C5", "Kiran", "9876543214", "kiran@example.com", true),
                null, 4.9),
            new Supplier("S104", "Prime Materials", "STEEL", "ACTIVE",
                null, null, 4.2)
        );

        System.out.println("========== SUPPLIER CONTACT RESOLUTION ==========");

        suppliers.forEach(s -> {
            System.out.println("\nSupplier: " + s.name);

            if (!s.status.equals("ACTIVE")) {
                System.out.println("Status: SUPPLIER INACTIVE");
                return;
            }

            Optional<Contact> selected = resolveContact(s);

            selected.filter(c -> c.phone.matches("\\d{10}"))
                .ifPresentOrElse(
                    c -> {
                        System.out.println("Selected Contact: " + c.name);
                        System.out.println("Phone: " + c.phone);
                    },
                    () -> System.out.println("Status: NO AVAILABLE VALID CONTACT")
                );
        });

        // Find the highest-rated active supplier with an available contact.
        Optional<Supplier> best = suppliers.stream()
            .filter(s -> s.status.equals("ACTIVE"))
            .filter(s -> s.category.equals("STEEL"))
            .filter(s -> resolveContact(s)
                .filter(c -> c.phone.matches("\\d{10}")).isPresent())
            .max(Comparator.comparingDouble(s -> s.rating));

        best.ifPresent(s -> {
            System.out.println("\n========== BEST SUPPLIER ==========");
            System.out.println("Supplier: " + s.name);
            System.out.println("Rating: " + s.rating);
            System.out.println("Selected Contact: " +
                resolveContact(s).map(c -> c.name).orElse("Not Available"));
        });
    }
}