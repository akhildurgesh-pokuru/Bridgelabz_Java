/*
 * Adapter Pattern
 * Allows two incompatible interfaces to work together.
 */

// Existing old system
class OldPaymentSystem {

    void makePayment() {
        System.out.println("Payment processed using old system.");
    }
}

// New interface required by the application
interface NewPaymentSystem {
    void pay();
}

// Adapter connects the old system to the new interface
class PaymentAdapter implements NewPaymentSystem {

    OldPaymentSystem oldSystem = new OldPaymentSystem();

    public void pay() {
        oldSystem.makePayment();
    }
}

public class AdapterPattern {
    public static void main(String[] args) {

        NewPaymentSystem payment = new PaymentAdapter();

        payment.pay();
    }
}