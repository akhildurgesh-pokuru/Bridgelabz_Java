import java.util.*;

public class EmployeeHierarchy {

    /*
     * Retrieves an employee's direct manager and higher-level manager.
     * flatMap navigates the reporting hierarchy without nested Optional
     * objects, and orElseThrow handles employees who do not exist.
     */

    static class EmployeeNotFoundException extends RuntimeException {
        EmployeeNotFoundException(String message) {
            super(message);
        }
    }

    static class Employee {
        String id, name, department;
        double salary;
        Optional<String> managerId;

        Employee(String id, String name, String department,
                 double salary, String managerId) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
            this.managerId = Optional.ofNullable(managerId);
        }
    }

    static class EmployeeRepository {
        Map<String, Employee> employees = new HashMap<>();

        void add(Employee e) {
            if (employees.putIfAbsent(e.id, e) != null) {
                throw new IllegalArgumentException("Duplicate employee ID: " + e.id);
            }
        }

        Optional<Employee> findById(String id) {
            return Optional.ofNullable(employees.get(id));
        }

        Optional<Employee> getManager(Employee e) {
            return e.managerId.flatMap(this::findById);
        }
    }

    public static void main(String[] args) {

        EmployeeRepository repo = new EmployeeRepository();

        repo.add(new Employee("E101", "Raj", "IT", 150000, "E102"));
        repo.add(new Employee("E102", "Priya", "IT", 180000, "E103"));
        repo.add(new Employee("E103", "Arjun", "IT", 220000, null));
        repo.add(new Employee("E104", "Sneha", "HR", 90000, "E105"));
        repo.add(new Employee("E105", "Kiran", "HR", 120000, null));

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        String id = sc.nextLine();

        try {
            Employee employee = repo.findById(id)
                .orElseThrow(() ->
                    new EmployeeNotFoundException("Employee not found."));

            Optional<Employee> manager = repo.getManager(employee);

            // flatMap obtains the manager's manager directly.
            Optional<Employee> higherManager = manager
                .flatMap(repo::getManager);

            System.out.println("\n========== EMPLOYEE HIERARCHY ==========");
            System.out.println("Employee: " + employee.name);

            if (manager.isPresent()) {
                System.out.println("Direct Manager: " + manager.get().name);
                System.out.println("Manager Salary Above 100000: " +
                    manager.filter(m -> m.salary > 100000).isPresent());
            } else {
                System.out.println("Direct Manager: Not Available");
                System.out.println("Hierarchy Status: TOP LEVEL EMPLOYEE");
            }

            if (manager.isPresent()) {
                System.out.println("Manager's Manager: " +
                    higherManager.map(m -> m.name).orElse("Not Available"));

                System.out.println("Hierarchy Status: " +
                    (higherManager.isPresent() ? "COMPLETE" : "PARTIAL"));
            }

        } catch (EmployeeNotFoundException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        sc.close();
    }
}