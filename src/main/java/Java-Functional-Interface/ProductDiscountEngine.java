import java.util.*;
import java.util.function.*;

public class ProductDiscountEngine {

    /*
     * Calculates product discounts using membership and category policies.
     * Functional composition combines discounts, calculates the selling price,
     * and applies an additional one-time discount when eligible.
     */

    static class Product {
        String id, name, category, membership;
        double price;

        Product(String id, String name, String category,
                String membership, double price) {
            this.id = id;
            this.name = name;
            this.category = category;
            this.membership = membership;
            this.price = price;
        }
    }

    @FunctionalInterface
    interface DiscountPolicy {
        double discount(Product product);
    }

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
            new Product("PR101", "Laptop", "ELECTRONICS", "PLATINUM", 80000),
            new Product("PR102", "Shirt", "FASHION", "GOLD", 2000),
            new Product("PR103", "Rice", "GROCERY", "SILVER", 3000),
            new Product("PR104", "Phone", "ELECTRONICS", "REGULAR", 6000)
        );

        // Membership discount policy.
        DiscountPolicy membershipDiscount = p -> {
            switch (p.membership.toUpperCase()) {
                case "SILVER": return 5;
                case "GOLD": return 10;
                case "PLATINUM": return 15;
                default: return 0;
            }
        };

        // Category discount policy.
        Function<Product, Double> categoryDiscount = p -> {
            switch (p.category.toUpperCase()) {
                case "ELECTRONICS": return 5.0;
                case "FASHION": return 10.0;
                case "GROCERY": return 2.0;
                default: return 0.0;
            }
        };

        // Calculate the discounted price using two input values.
        BiFunction<Double, Double, Double> calculatePrice =
            (price, discount) -> price * (1 - discount / 100);

        // Apply an additional 100 discount only if price exceeds 5,000.
        UnaryOperator<Double> extraDiscount =
            price -> price > 5000 ? price - 100 : price;

        System.out.println("========== PRODUCT INVOICES ==========");

        products.forEach(p -> {
            if (p.price <= 0) {
                System.out.println("Invalid price for " + p.name);
                return;
            }

            double member = membershipDiscount.discount(p);
            double category = categoryDiscount.apply(p);

            // Total discount is limited to 25%.
            double totalDiscount = Math.min(25, member + category);

            double discountedPrice =
                calculatePrice.apply(p.price, totalDiscount);

            double finalPrice = extraDiscount.apply(discountedPrice);

            System.out.println("\nProduct: " + p.name);
            System.out.println("Original Price: " + p.price);
            System.out.println("Membership Discount: " + member + "%");
            System.out.println("Category Discount: " + category + "%");
            System.out.println("Total Discount Applied: " + totalDiscount + "%");
            System.out.println("Final Price: " + Math.max(0, finalPrice));
        });
    }
}