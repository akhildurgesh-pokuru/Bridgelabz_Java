/*
 * Prototype Pattern
 * Creates a new object by cloning an existing object.
 */
class Employee implements Cloneable {

    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Creates a copy of the current object
    public Employee clone() {
        try {
            return (Employee) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    void display() {
        System.out.println(id + " " + name);
    }
}

public class PrototypePattern {
    public static void main(String[] args) {

        Employee original = new Employee(101, "Rahul");

        // Create a copy without constructing a new Employee manually
        Employee copy = original.clone();

        original.display();
        copy.display();

        System.out.println(original == copy);
    }
}