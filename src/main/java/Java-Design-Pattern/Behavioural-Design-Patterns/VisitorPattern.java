/*
 * Visitor Pattern
 * Adds new operations to existing object structures
 * without changing the element classes.
 */
interface Product {
    void accept(Visitor visitor);
}

class Book implements Product {

    double price;

    Book(double price) {
        this.price = price;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class Electronics implements Product {

    double price;

    Electronics(double price) {
        this.price = price;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

// Visitor defines operations for each product type
interface Visitor {
    void visit(Book book);
    void visit(Electronics electronics);
}

class TaxVisitor implements Visitor {

    public void visit(Book book) {

        double tax = book.price * 0.05;

        System.out.println("Book Tax: " + tax);
    }

    public void visit(Electronics electronics) {

        double tax = electronics.price * 0.18;

        System.out.println("Electronics Tax: " + tax);
    }
}

public class VisitorPattern {
    public static void main(String[] args) {

        Product book = new Book(1000);
        Product laptop = new Electronics(50000);

        Visitor taxCalculator = new TaxVisitor();

        book.accept(taxCalculator);
        laptop.accept(taxCalculator);
    }
}