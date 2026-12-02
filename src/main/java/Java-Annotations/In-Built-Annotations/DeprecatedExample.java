/*
 * Demonstrates the @Deprecated annotation.
 * It indicates that a method or class should not be used
 * because a better or newer alternative may be available.
 */

class Payment {

    @Deprecated
    void oldPaymentMethod() {
        System.out.println("Payment using old method");
    }

    void newPaymentMethod() {
        System.out.println("Payment using new method");
    }
}

public class DeprecatedExample {

    public static void main(String[] args) {

        Payment payment = new Payment();

        // Calling a deprecated method may produce a compiler warning.
        payment.oldPaymentMethod();

        payment.newPaymentMethod();
    }
}