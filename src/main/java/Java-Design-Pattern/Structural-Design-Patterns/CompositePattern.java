/*
 * Composite Pattern
 * Treats individual objects and groups of objects uniformly.
 */
import java.util.ArrayList;
import java.util.List;

interface EmployeeComponent {
    void showDetails();
}

// Individual employee
class EmployeeLeaf implements EmployeeComponent {

    String name;

    EmployeeLeaf(String name) {
        this.name = name;
    }

    public void showDetails() {
        System.out.println("Employee: " + name);
    }
}

// Group of employees
class Manager implements EmployeeComponent {

    String name;
    List<EmployeeComponent> employees = new ArrayList<>();

    Manager(String name) {
        this.name = name;
    }

    void add(EmployeeComponent employee) {
        employees.add(employee);
    }

    public void showDetails() {
        System.out.println("Manager: " + name);

        // Display all child components
        for (EmployeeComponent employee : employees) {
            employee.showDetails();
        }
    }
}

public class CompositePattern {
    public static void main(String[] args) {

        EmployeeLeaf e1 = new EmployeeLeaf("Rahul");
        EmployeeLeaf e2 = new EmployeeLeaf("Priya");

        Manager manager = new Manager("John");

        manager.add(e1);
        manager.add(e2);

        manager.showDetails();
    }
}