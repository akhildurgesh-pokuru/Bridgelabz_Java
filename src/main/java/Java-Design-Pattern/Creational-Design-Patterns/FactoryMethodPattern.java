/*
 * Factory Method Pattern
 * Creates objects without exposing the object creation logic
 * directly to the client.
 */
interface Shape {
    void draw();
}

class Circle implements Shape {
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Rectangle implements Shape {
    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}

// Factory class decides which object to create
class ShapeFactory {

    static Shape getShape(String type) {

        if (type.equalsIgnoreCase("circle")) {
            return new Circle();
        } else if (type.equalsIgnoreCase("rectangle")) {
            return new Rectangle();
        }

        throw new IllegalArgumentException("Invalid shape");
    }
}

public class FactoryMethodPattern {
    public static void main(String[] args) {

        Shape s1 = ShapeFactory.getShape("circle");
        Shape s2 = ShapeFactory.getShape("rectangle");

        s1.draw();
        s2.draw();
    }
}