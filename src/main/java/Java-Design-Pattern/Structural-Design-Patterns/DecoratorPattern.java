/*
 * Decorator Pattern
 * Adds additional functionality to an object dynamically.
 */
interface Coffee {
    double cost();
}

class SimpleCoffee implements Coffee {

    public double cost() {
        return 50;
    }
}

// Adds milk to coffee
class MilkDecorator implements Coffee {

    Coffee coffee;

    MilkDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    public double cost() {
        return coffee.cost() + 10;
    }
}

// Adds sugar to coffee
class SugarDecorator implements Coffee {

    Coffee coffee;

    SugarDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    public double cost() {
        return coffee.cost() + 5;
    }
}

public class DecoratorPattern {
    public static void main(String[] args) {

        Coffee coffee = new SimpleCoffee();

        // Add milk and sugar
        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);

        System.out.println("Total Coffee Cost: " + coffee.cost());
    }
}