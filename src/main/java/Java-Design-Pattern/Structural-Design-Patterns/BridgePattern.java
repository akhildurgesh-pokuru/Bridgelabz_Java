/*
 * Bridge Pattern
 * Separates abstraction from implementation.
 * Both can change independently.
 */
interface Color {
    void applyColor();
}

class Red implements Color {
    public void applyColor() {
        System.out.println("Red color");
    }
}

class Blue implements Color {
    public void applyColor() {
        System.out.println("Blue color");
    }
}

abstract class Shape {

    protected Color color;

    Shape(Color color) {
        this.color = color;
    }

    abstract void draw();
}

class Circle extends Shape {

    Circle(Color color) {
        super(color);
    }

    void draw() {
        System.out.print("Circle with ");
        color.applyColor();
    }
}

class Square extends Shape {

    Square(Color color) {
        super(color);
    }

    void draw() {
        System.out.print("Square with ");
        color.applyColor();
    }
}

public class BridgePattern {
    public static void main(String[] args) {

        Shape circle = new Circle(new Red());
        Shape square = new Square(new Blue());

        circle.draw();
        square.draw();
    }
}