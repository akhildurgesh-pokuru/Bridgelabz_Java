import java.util.*;

public class ProductRecommendation {

    /*
     * Searches products and calculates their selling prices safely.
     * flatMap retrieves an optional promotional price, while orElseGet
     * provides a fallback response when a product does not exist.
     */

    static class Product {
        String id, name, availability, category;
        double originalPrice;
        Optional<Double> promotionalPrice;

        Product(String id, String name, double originalPrice,
                Double promo, String availability, String category) {
            this.id = id;
            this.name = name;
            this.originalPrice = originalPrice;
            this.promotionalPrice = Optional.ofNullable(promo);
            this.availability = availability;
            this.category = category;
        }
    }

    static class ProductRepository {
        List<Product> products;

        ProductRepository(List<Product> products) {
            this.products = products;
        }

        Optional<Product> findById(String id) {
            return products.stream()
                .filter(p -> p.id.equals(id))
                .findFirst();
        }
    }

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
            new Product("PR101", "Laptop", 80000, 70000.0, "AVAILABLE", "ELECTRONICS"),
            new Product("PR102", "Mobile", 30000, null, "AVAILABLE", "ELECTRONICS"),
            new Product("PR103", "Headphones", 5000, 6000.0, "AVAILABLE", "ACCESSORIES"),
            new Product("PR104", "Monitor", 15000, 12000.0, "OUT_OF_STOCK", "ELECTRONICS")
        );

        ProductRepository repo = new ProductRepository(products);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product ID: ");
        String id = sc.nextLine();

        Optional<Product> product = repo.findById(id);

        System.out.println("\n========== PRODUCT SEARCH ==========");

        if (!product.isPresent()) {
            System.out.println("PRODUCT NOT FOUND");
            System.out.println(product.map(p -> p.name)
                .orElseGet(() -> "No product information available."));
            sc.close();
            return;
        }

        Optional<Product> available = product
            .filter(p -> p.availability.equals("AVAILABLE"));

        if (!available.isPresent()) {
            System.out.println("Product is NOT AVAILABLE.");
            sc.close();
            return;
        }

        Product p = available.get();

        if (p.originalPrice <= 0) {
            System.out.println("Invalid original price.");
            sc.close();
            return;
        }

        // flatMap avoids Optional<Optional<Double>>.
        Optional<Double> validPromo = Optional.of(p)
            .flatMap(item -> item.promotionalPrice)
            .filter(price -> price >= 0 && price < p.originalPrice);

        double finalPrice = validPromo.orElse(p.originalPrice);

        System.out.println("Product: " + p.name);
        System.out.println("Original Price: " + p.originalPrice);

        if (validPromo.isPresent()) {
            System.out.println("Promotional Price: " + validPromo.get());
        } else if (p.promotionalPrice.isPresent()) {
            System.out.println("Promotional Price: Invalid Offer");
        } else {
            System.out.println("Promotional Price: Not Available");
        }

        System.out.println("Final Price: " + finalPrice);

        sc.close();
    }
}