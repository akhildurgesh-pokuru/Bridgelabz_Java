/*
 * Strategy Pattern
 * Allows different algorithms to be selected at runtime.
 */
interface PaymentStrategy {
    void pay(double amount);
}

class CreditCardPayment implements PaymentStrategy {

    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}

class UPIPayment implements PaymentStrategy {

    public void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI.");
    }
}

class ShoppingCart {

    PaymentStrategy strategy;

    ShoppingCart(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    void checkout(double amount) {
        strategy.pay(amount);
    }
}

public class StrategyPattern {
    public static void main(String[] args) {

        // Choose UPI payment
        ShoppingCart cart = new ShoppingCart(new UPIPayment());

        cart.checkout(1500);

        // Change payment strategy at runtime
        cart = new ShoppingCart(new CreditCardPayment());

        cart.checkout(2500);
    }
}