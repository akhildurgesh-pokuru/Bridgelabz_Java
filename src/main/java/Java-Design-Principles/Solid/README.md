# SOLID Principles in Java

## Introduction

SOLID is a collection of five object-oriented software design principles used to develop maintainable, flexible, scalable and loosely coupled applications.

These principles help developers organize classes, manage dependencies, reduce unnecessary modifications and improve the overall structure of software systems.

The SOLID principles were popularized by Robert C. Martin.

## SOLID Principles Overview

| Letter | Principle | Description |
|---|---|---|
| S | Single Responsibility Principle | A class should have one reason to change |
| O | Open/Closed Principle | Software entities should be open for extension but closed for modification |
| L | Liskov Substitution Principle | Subtypes should be substitutable for their parent types |
| I | Interface Segregation Principle | Clients should not depend on interfaces they do not use |
| D | Dependency Inversion Principle | High-level and low-level modules should depend on abstractions |

## 1. Single Responsibility Principle (SRP)

### Introduction

The Single Responsibility Principle states that a class should have only one reason to change.

A class should focus on one responsibility rather than handling multiple unrelated responsibilities.

For example, employee data management, report generation and database operations should not all be implemented inside a single Employee class.

### Violation of SRP

```java
class Employee {

    private String name;
    private double salary;

    Employee(String name, double salary) {

        this.name = name;
        this.salary = salary;
    }

    void calculateSalary() {

        System.out.println("Salary: " + salary);
    }

    void saveToDatabase() {

        System.out.println("Saving employee to database");
    }

    void generateReport() {

        System.out.println("Generating employee report");
    }
}
```

### Problems

The Employee class has multiple responsibilities:

- Managing employee data.
- Calculating employee salary.
- Saving employee data.
- Generating employee reports.

A modification to database logic or report generation requires changing the Employee class.

### Implementation Using SRP

```java
class Employee {

    private final String name;
    private final double salary;

    Employee(String name, double salary) {

        this.name = name;
        this.salary = salary;
    }

    String getName() {
        return name;
    }

    double getSalary() {
        return salary;
    }
}

class SalaryCalculator {

    double calculateAnnualSalary(Employee employee) {

        return employee.getSalary() * 12;
    }
}

class EmployeeRepository {

    void save(Employee employee) {

        System.out.println(
            "Saving employee: " + employee.getName()
        );
    }
}

class ReportGenerator {

    void generateReport(Employee employee) {

        System.out.println(
            "Employee Name: " + employee.getName()
        );

        System.out.println(
            "Monthly Salary: " + employee.getSalary()
        );
    }
}

public class Main {

    public static void main(String[] args) {

        Employee employee = new Employee("Rahul", 50000);

        SalaryCalculator calculator =
            new SalaryCalculator();

        EmployeeRepository repository =
            new EmployeeRepository();

        ReportGenerator report = new ReportGenerator();

        System.out.println(
            "Annual Salary: "
            + calculator.calculateAnnualSalary(employee)
        );

        repository.save(employee);

        report.generateReport(employee);
    }
}
```

### Expected Output

```text
Annual Salary: 600000.0
Saving employee: Rahul
Employee Name: Rahul
Monthly Salary: 50000.0
```

The database operation is simulated using a print statement.

### Explanation

Each class has a separate responsibility.

| Class | Responsibility |
|---|---|
| Employee | Stores employee information |
| SalaryCalculator | Performs salary calculations |
| EmployeeRepository | Handles employee persistence |
| ReportGenerator | Generates employee reports |

Changes to report generation do not require modifying salary calculation logic.

### Benefits

- Improves class organization.
- Simplifies testing and debugging.
- Reduces unnecessary dependencies.
- Improves code maintainability.
- Makes classes easier to understand.

### Real-World Use Cases

- Separating controllers, services and repositories.
- Separating authentication and authorization.
- Separating payment processing and invoice generation.
- Separating business logic from database operations.

## 2. Open/Closed Principle (OCP)

### Introduction

The Open/Closed Principle states that software entities such as classes, methods and modules should be open for extension but closed for modification.

New functionality should ideally be added by extending existing behavior rather than repeatedly modifying existing, tested code.

### Violation of OCP

```java
class PaymentService {

    void processPayment(String paymentType) {

        if (paymentType.equals("CreditCard")) {

            System.out.println("Credit card payment");

        } else if (paymentType.equals("UPI")) {

            System.out.println("UPI payment");

        } else if (paymentType.equals("Cash")) {

            System.out.println("Cash payment");
        }
    }
}
```

### Problems

Whenever a new payment method is introduced, the PaymentService class must be modified.

As more payment methods are added, the conditional statements become increasingly complex.

### Implementation Using OCP

```java
interface Payment {

    void pay(double amount);
}

class CreditCardPayment implements Payment {

    @Override
    public void pay(double amount) {

        System.out.println(
            "Credit Card Payment: " + amount
        );
    }
}

class UPIPayment implements Payment {

    @Override
    public void pay(double amount) {

        System.out.println(
            "UPI Payment: " + amount
        );
    }
}

class CashPayment implements Payment {

    @Override
    public void pay(double amount) {

        System.out.println(
            "Cash Payment: " + amount
        );
    }
}

class PaymentService {

    void processPayment(Payment payment, double amount) {

        payment.pay(amount);
    }
}

public class Main {

    public static void main(String[] args) {

        PaymentService service = new PaymentService();

        service.processPayment(
            new CreditCardPayment(), 5000
        );

        service.processPayment(
            new UPIPayment(), 2000
        );

        service.processPayment(
            new CashPayment(), 1000
        );
    }
}
```

### Expected Output

```text
Credit Card Payment: 5000.0
UPI Payment: 2000.0
Cash Payment: 1000.0
```

### Adding a New Payment Method

```java
class DebitCardPayment implements Payment {

    @Override
    public void pay(double amount) {

        System.out.println(
            "Debit Card Payment: " + amount
        );
    }
}
```

The new payment method can be used without modifying the PaymentService class.

```java
service.processPayment(
    new DebitCardPayment(), 3000
);
```

### Expected Output

```text
Debit Card Payment: 3000.0
```

### Explanation

The PaymentService class is:

- Open for extension because new payment implementations can be created.
- Closed for modification because its existing processing logic does not need to change for each new payment method.

### Benefits

- Simplifies the addition of new functionality.
- Reduces modifications to existing code.
- Improves software flexibility.
- Reduces regression risks.
- Encourages polymorphism and abstraction.

### Real-World Use Cases

- Payment processing systems.
- Notification systems.
- Discount calculation systems.
- File format processing.
- Plugin-based applications.
- Strategy design pattern implementation.

## 3. Liskov Substitution Principle (LSP)

### Introduction

The Liskov Substitution Principle states that objects of a child class should be able to replace objects of their parent class without breaking the expected behavior of the application.

A subclass must preserve the behavioral contract defined by its parent class.

### Violation of LSP

```java
class Bird {

    void fly() {

        System.out.println("Bird is flying");
    }
}

class Sparrow extends Bird {

    @Override
    void fly() {

        System.out.println("Sparrow is flying");
    }
}

class Penguin extends Bird {

    @Override
    void fly() {

        throw new UnsupportedOperationException(
            "Penguins cannot fly"
        );
    }
}

public class Main {

    static void makeBirdFly(Bird bird) {

        bird.fly();
    }

    public static void main(String[] args) {

        makeBirdFly(new Sparrow());

        makeBirdFly(new Penguin());
    }
}
```

### Expected Output

```text
Sparrow is flying
Exception: Penguins cannot fly
```

### Problems

The Penguin class inherits the fly() method even though penguins cannot fly.

Replacing a Bird object with a Penguin object breaks the expected behavior of makeBirdFly().

### Implementation Using LSP

```java
interface Bird {

    void eat();
}

interface FlyingBird extends Bird {

    void fly();
}

class Sparrow implements FlyingBird {

    @Override
    public void eat() {

        System.out.println("Sparrow is eating");
    }

    @Override
    public void fly() {

        System.out.println("Sparrow is flying");
    }
}

class Penguin implements Bird {

    @Override
    public void eat() {

        System.out.println("Penguin is eating");
    }

    public void swim() {

        System.out.println("Penguin is swimming");
    }
}

public class Main {

    static void feedBird(Bird bird) {

        bird.eat();
    }

    static void makeBirdFly(FlyingBird bird) {

        bird.fly();
    }

    public static void main(String[] args) {

        Sparrow sparrow = new Sparrow();
        Penguin penguin = new Penguin();

        feedBird(sparrow);
        feedBird(penguin);

        makeBirdFly(sparrow);

        penguin.swim();
    }
}
```

### Expected Output

```text
Sparrow is eating
Penguin is eating
Sparrow is flying
Penguin is swimming
```

### Explanation

The Bird interface defines behavior common to all birds.

The FlyingBird interface defines flying behavior only for birds capable of flying.

A Penguin is no longer incorrectly required to implement flying behavior.

### Important Rules

- Subclasses should preserve expected parent-class behavior.
- Subclasses should not introduce unexpected restrictions.
- Subclasses should not weaken guarantees provided by the parent.
- Overridden methods should respect the original behavioral contract.
- Inheritance should represent a valid relationship.

### Benefits

- Improves reliability of inheritance.
- Prevents unexpected runtime behavior.
- Supports safe polymorphism.
- Improves software extensibility.
- Encourages appropriate class hierarchies.

### Real-World Use Cases

- Vehicle classification systems.
- Shape-based applications.
- Banking account hierarchies.
- File processing implementations.
- Device management systems.
- Collection implementations.

## 4. Interface Segregation Principle (ISP)

### Introduction

The Interface Segregation Principle states that a class should not be forced to implement methods that it does not require.

Instead of creating one large interface containing unrelated operations, developers should create smaller, focused interfaces.

### Violation of ISP

```java
interface Machine {

    void print();

    void scan();

    void fax();
}

class BasicPrinter implements Machine {

    @Override
    public void print() {

        System.out.println("Printing document");
    }

    @Override
    public void scan() {

        throw new UnsupportedOperationException(
            "Scanning is not supported"
        );
    }

    @Override
    public void fax() {

        throw new UnsupportedOperationException(
            "Fax is not supported"
        );
    }
}
```

### Problems

The BasicPrinter class is forced to implement scan() and fax() even though it does not support those operations.

This creates unnecessary dependencies and potential runtime errors.

### Implementation Using ISP

```java
interface Printer {

    void print();
}

interface ScannerDevice {

    void scan();
}

interface FaxMachine {

    void fax();
}

class BasicPrinter implements Printer {

    @Override
    public void print() {

        System.out.println("Printing document");
    }
}

class AdvancedPrinter implements
        Printer, ScannerDevice, FaxMachine {

    @Override
    public void print() {

        System.out.println("Printing document");
    }

    @Override
    public void scan() {

        System.out.println("Scanning document");
    }

    @Override
    public void fax() {

        System.out.println("Sending fax");
    }
}

public class Main {

    public static void main(String[] args) {

        BasicPrinter basicPrinter =
            new BasicPrinter();

        basicPrinter.print();

        AdvancedPrinter advancedPrinter =
            new AdvancedPrinter();

        advancedPrinter.print();
        advancedPrinter.scan();
        advancedPrinter.fax();
    }
}
```

### Expected Output

```text
Printing document
Printing document
Scanning document
Sending fax
```

### Explanation

The large Machine interface is divided into three smaller interfaces.

| Interface | Responsibility |
|---|---|
| Printer | Printing functionality |
| ScannerDevice | Scanning functionality |
| FaxMachine | Fax functionality |

Each class implements only the interfaces required by its functionality.

### Benefits

- Reduces unnecessary dependencies.
- Improves interface readability.
- Prevents unused method implementations.
- Improves code flexibility.
- Encourages loosely coupled components.
- Simplifies interface implementation.

### Real-World Use Cases

- User permission systems.
- Hardware device interfaces.
- Payment gateway interfaces.
- Microservice communication.
- File reading and writing services.
- Notification delivery interfaces.

## 5. Dependency Inversion Principle (DIP)

### Introduction

The Dependency Inversion Principle states that high-level modules should not depend directly on low-level modules. Both should depend on abstractions.

Abstractions should not depend on implementation details. Implementation details should depend on abstractions.

This principle reduces tight coupling between classes and makes applications easier to modify and test.

### Violation of DIP

```java
class MySQLDatabase {

    void saveData() {

        System.out.println(
            "Saving data to MySQL"
        );
    }
}

class UserService {

    private final MySQLDatabase database =
        new MySQLDatabase();

    void saveUser() {

        database.saveData();
    }
}

public class Main {

    public static void main(String[] args) {

        UserService service = new UserService();

        service.saveUser();
    }
}
```

### Problems

The UserService class directly depends on MySQLDatabase.

If the application needs to switch to PostgreSQL or MongoDB, the UserService class must be modified.

This is known as tight coupling.

### Implementation Using DIP

```java
interface Database {

    void saveData();
}

class MySQLDatabase implements Database {

    @Override
    public void saveData() {

        System.out.println(
            "Saving data to MySQL"
        );
    }
}

class PostgreSQLDatabase implements Database {

    @Override
    public void saveData() {

        System.out.println(
            "Saving data to PostgreSQL"
        );
    }
}

class MongoDBDatabase implements Database {

    @Override
    public void saveData() {

        System.out.println(
            "Saving data to MongoDB"
        );
    }
}

class UserService {

    private final Database database;

    UserService(Database database) {

        this.database = database;
    }

    void saveUser() {

        database.saveData();
    }
}

public class Main {

    public static void main(String[] args) {

        UserService mysqlService =
            new UserService(new MySQLDatabase());

        mysqlService.saveUser();

        UserService postgresService =
            new UserService(new PostgreSQLDatabase());

        postgresService.saveUser();

        UserService mongoService =
            new UserService(new MongoDBDatabase());

        mongoService.saveUser();
    }
}
```

### Expected Output

```text
Saving data to MySQL
Saving data to PostgreSQL
Saving data to MongoDB
```

The database implementations are simulated using print statements.

### Explanation

The UserService class depends on the Database interface instead of a specific database implementation.

Any database implementing the Database interface can be supplied to UserService.

This makes it possible to switch database implementations without modifying the service logic.

### Dependency Structure

Without DIP:

```text
UserService
     |
     v
MySQLDatabase
```

With DIP:

```text
       UserService
            |
            v
     Database Interface
       /      |      \
      /       |       \
   MySQL  PostgreSQL  MongoDB
```

## Dependency Injection

Dependency Injection is a technique used to provide dependencies to a class from outside instead of creating them internally.

The previous example demonstrates constructor-based dependency injection.

```java
UserService(Database database) {

    this.database = database;
}
```

### Types of Dependency Injection

| Type | Description |
|---|---|
| Constructor Injection | Dependencies are supplied through the constructor |
| Setter Injection | Dependencies are supplied through setter methods |
| Field Injection | Dependencies are assigned directly to fields, typically by a framework |

Constructor injection is generally preferred for required dependencies because it makes dependencies explicit and allows them to be declared final.

Dependency Inversion is a design principle, while Dependency Injection is an implementation technique that can help achieve it.

### Benefits

- Reduces tight coupling.
- Improves application flexibility.
- Simplifies unit testing.
- Supports interchangeable implementations.
- Improves maintainability.
- Encourages abstraction.
- Supports dependency injection frameworks.

### Real-World Use Cases

- Database management systems.
- Spring Framework dependency injection.
- Payment gateway integration.
- Logging frameworks.
- Email and SMS notification services.
- Repository and service layer architecture.

## 6. SOLID Principles Comparison

| Principle | Main Objective | Common Implementation |
|---|---|---|
| SRP | Separate responsibilities | Focused classes |
| OCP | Extend functionality without modifying existing logic | Interfaces and polymorphism |
| LSP | Ensure safe substitution | Correct inheritance and behavioral contracts |
| ISP | Avoid unnecessary interface dependencies | Small, focused interfaces |
| DIP | Reduce dependency on concrete implementations | Abstraction and dependency injection |

## 7. SOLID Principles in Application Architecture

A typical Java application can apply SOLID principles through a layered architecture.

```text
Application
     |
     v
Controller Layer
     |
     v
Service Layer
     |
     v
Repository Interface
     |
     v
Repository Implementation
     |
     v
Database
```

### Application of SOLID

| Principle | Application |
|---|---|
| SRP | Controllers, services and repositories have separate responsibilities |
| OCP | New service implementations can be added without modifying existing consumers |
| LSP | Compatible repository implementations can replace one another |
| ISP | Separate interfaces are created for different responsibilities |
| DIP | Services depend on repository interfaces instead of concrete database classes |

## 8. SOLID Principles and Design Patterns

| SOLID Principle | Related Design Patterns |
|---|---|
| SRP | Facade, Command |
| OCP | Strategy, Decorator, Factory Method |
| LSP | Strategy, Template Method |
| ISP | Adapter, Role Interface |
| DIP | Factory Method, Abstract Factory, Dependency Injection |

Design patterns can help implement SOLID principles, but using a design pattern does not automatically guarantee that the principles are satisfied.

## Advantages

- Improves code maintainability.
- Promotes loosely coupled software.
- Supports code reusability.
- Simplifies application testing.
- Reduces unnecessary dependencies.
- Improves software extensibility.
- Encourages modular programming.
- Reduces the impact of modifications.
- Supports scalable application architecture.

## Disadvantages and Limitations

- Can increase the number of classes and interfaces.
- Requires careful architectural planning.
- May introduce unnecessary abstraction in small applications.
- Can increase the learning curve for beginners.
- Excessive implementation can lead to overengineering.
- Requires developers to understand object-oriented programming concepts.

## Best Practices

- Assign clear responsibilities to classes.
- Prefer meaningful abstractions.
- Avoid unnecessary conditional chains for extensible behavior.
- Ensure subclasses preserve parent-type contracts.
- Keep interfaces small and focused.
- Depend on abstractions when implementations need to vary.
- Use constructor injection for required dependencies.
- Prefer composition over inheritance when appropriate.
- Avoid introducing complexity without a practical requirement.

## Real-World Use Cases

- Enterprise Java applications.
- Spring Boot applications.
- Banking management systems.
- E-commerce platforms.
- Employee management systems.
- Microservice architectures.
- REST API development.
- Payment processing applications.
- Database management applications.
- Notification systems.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Programming language |
| OOP | Object-oriented software design |
| Interfaces | Abstraction and loose coupling |
| Inheritance | Establishing valid class hierarchies |
| Polymorphism | Extending and substituting implementations |
| Dependency Injection | Providing interchangeable dependencies |
| JUnit | Unit testing |
| Git | Version control |
| GitHub | Source code management |

## Learning Outcomes

- Understanding all five SOLID principles.
- Identifying violations of software design principles.
- Implementing the Single Responsibility Principle.
- Extending functionality using the Open/Closed Principle.
- Understanding safe inheritance through the Liskov Substitution Principle.
- Designing focused interfaces using the Interface Segregation Principle.
- Reducing tight coupling using the Dependency Inversion Principle.
- Understanding constructor-based dependency injection.
- Developing maintainable and testable Java applications.
- Building a foundation for enterprise software development.

## Conclusion

SOLID principles provide a structured approach to object-oriented software design. They help developers create applications that are modular, flexible, maintainable and easier to test.

By applying SOLID principles appropriately, developers can reduce unnecessary dependencies, improve code organization and build software systems that can adapt to changing requirements without introducing unnecessary complexity.