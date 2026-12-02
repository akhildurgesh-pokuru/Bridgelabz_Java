/*
 * Demonstrates the @Override annotation in Java.
 * It ensures that the child class correctly overrides
 * a method that is already defined in the parent class.
 */

class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {

    // Overrides the parent class method.
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class OverrideExample {

    public static void main(String[] args) {

        Animal animal = new Dog();

        // Calls the overridden method.
        animal.sound();
    }
}