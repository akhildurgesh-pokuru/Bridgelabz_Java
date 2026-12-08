# DRY Principle – Don't Repeat Yourself

## Introduction

DRY stands for Don't Repeat Yourself. It is a software development principle that focuses on reducing duplication of code, logic and business rules within an application.

The main objective of the DRY principle is to ensure that every piece of knowledge or business logic has a single, authoritative representation within a system.

Instead of writing the same logic repeatedly in different parts of an application, developers should create reusable methods, classes or components.

This improves code readability, maintainability, consistency and reusability.

## 1. Understanding the DRY Principle

Consider an application that calculates the total price of different products.

Instead of implementing the same calculation separately for every product, a common method can be created and reused.

### Without DRY Principle

```java
public class WithoutDRY {

    public static void main(String[] args) {

        double laptopPrice = 50000;
        double laptopTax = laptopPrice * 0.18;
        double laptopTotal = laptopPrice + laptopTax;

        double mobilePrice = 20000;
        double mobileTax = mobilePrice * 0.18;
        double mobileTotal = mobilePrice + mobileTax;

        double tabletPrice = 30000;
        double tabletTax = tabletPrice * 0.18;
        double tabletTotal = tabletPrice + tabletTax;

        System.out.println(laptopTotal);
        System.out.println(mobileTotal);
        System.out.println(tabletTotal);
    }
}
```

### Problems

- Tax calculation logic is repeated.
- Changing the tax percentage requires multiple modifications.
- Repeated logic increases the chances of errors.
- Code becomes difficult to maintain as the application grows.

### With DRY Principle

```java
public class WithDRY {

    private static final double TAX_RATE = 0.18;

    public static double calculateTotal(double price) {
        return price + (price * TAX_RATE);
    }

    public static void main(String[] args) {

        System.out.println(calculateTotal(50000));
        System.out.println(calculateTotal(20000));
        System.out.println(calculateTotal(30000));
    }
}
```

### Expected Output

```text
59000.0
23600.0
35400.0
```

The tax calculation logic is implemented only once and reused for different products.

If the tax percentage changes, only the TAX_RATE constant needs to be modified.

## 2. DRY Using Methods

Methods allow repeated programming logic to be placed inside a reusable block of code.

### Without DRY

```java
public class Main {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        System.out.println(a + b);

        int x = 30;
        int y = 40;

        System.out.println(x + y);
    }
}
```

### With DRY

```java
public class Main {

    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        System.out.println(add(10, 20));
        System.out.println(add(30, 40));
    }
}
```

### Expected Output

```text
30
70
```

This illustrates method extraction. In practice, a simple addition does not necessarily require a separate method unless it represents reusable application logic.

## 3. DRY Using Constants

Constants prevent repeated values from being defined in different parts of a program.

### Without DRY

```java
double employeeBonus = salary * 0.10;
double managerBonus = managerSalary * 0.10;
double staffBonus = staffSalary * 0.10;
```

### With DRY

```java
public class BonusCalculator {

    private static final double BONUS_RATE = 0.10;

    public static double calculateBonus(double salary) {
        return salary * BONUS_RATE;
    }

    public static void main(String[] args) {

        System.out.println(calculateBonus(50000));
        System.out.println(calculateBonus(80000));
        System.out.println(calculateBonus(30000));
    }
}
```

### Expected Output

```text
5000.0
8000.0
3000.0
```

The bonus percentage is maintained in a single location.

## 4. DRY Using Inheritance

Inheritance allows common properties and methods to be reused by multiple related classes.

### Without DRY

```java
class Car {

    void startEngine() {
        System.out.println("Engine started");
    }
}

class Bike {

    void startEngine() {
        System.out.println("Engine started");
    }
}
```

Both classes contain the same engine-starting logic.

### With DRY

```java
class Vehicle {

    void startEngine() {
        System.out.println("Engine started");
    }
}

class Car extends Vehicle {

    void drive() {
        System.out.println("Car is moving");
    }
}

class Bike extends Vehicle {

    void ride() {
        System.out.println("Bike is moving");
    }
}

public class Main {

    public static void main(String[] args) {

        Car car = new Car();
        car.startEngine();
        car.drive();

        Bike bike = new Bike();
        bike.startEngine();
        bike.ride();
    }
}
```

### Expected Output

```text
Engine started
Car is moving
Engine started
Bike is moving
```

The common functionality is defined inside the parent class and reused by its child classes.

Inheritance should be used when a genuine parent-child relationship exists. Composition may be more suitable for unrelated classes.

## 5. DRY Using Utility Classes

Utility classes contain reusable methods that can be accessed throughout an application.

### Example: Input Validation

```java
class ValidationUtils {

    private ValidationUtils() {
    }

    public static boolean isValidName(String name) {

        return name != null && !name.trim().isEmpty();
    }

    public static boolean isValidAge(int age) {

        return age >= 18 && age <= 100;
    }

    public static boolean isValidEmail(String email) {

        return email != null
                && email.matches(
                    "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$"
                );
    }
}

public class Main {

    public static void main(String[] args) {

        System.out.println(
            ValidationUtils.isValidName("Rahul")
        );

        System.out.println(
            ValidationUtils.isValidAge(21)
        );

        System.out.println(
            ValidationUtils.isValidEmail("rahul@gmail.com")
        );
    }
}
```

### Expected Output

```text
true
true
true
```

The validation methods can be reused by registration forms, employee management systems and other applications.

The email validation shown is a simplified educational example.

## 6. DRY Using Generics

Generics allow a single class or method to work with different data types.

### Without DRY

```java
public class Main {

    static void printIntegers(Integer[] values) {

        for (Integer value : values) {
            System.out.println(value);
        }
    }

    static void printStrings(String[] values) {

        for (String value : values) {
            System.out.println(value);
        }
    }
}
```

### With DRY

```java
public class Main {

    public static <T> void printArray(T[] values) {

        for (T value : values) {
            System.out.println(value);
        }
    }

    public static void main(String[] args) {

        Integer[] numbers = {10, 20, 30};

        String[] names = {
            "Rahul", "Priya", "Arjun"
        };

        printArray(numbers);
        printArray(names);
    }
}
```

### Expected Output

```text
10
20
30
Rahul
Priya
Arjun
```

A single generic method replaces multiple methods containing the same logic.

## 7. DRY Using Composition

Composition allows classes to reuse functionality by containing objects of other classes.

```java
class NotificationService {

    void sendNotification(String message) {

        System.out.println("Notification: " + message);
    }
}

class OrderService {

    private final NotificationService notificationService;

    OrderService(NotificationService notificationService) {

        this.notificationService = notificationService;
    }

    void placeOrder() {

        notificationService.sendNotification(
            "Order placed successfully"
        );
    }
}

class PaymentService {

    private final NotificationService notificationService;

    PaymentService(NotificationService notificationService) {

        this.notificationService = notificationService;
    }

    void processPayment() {

        notificationService.sendNotification(
            "Payment completed successfully"
        );
    }
}

public class Main {

    public static void main(String[] args) {

        NotificationService notification =
            new NotificationService();

        OrderService order = new OrderService(notification);

        PaymentService payment =
            new PaymentService(notification);

        order.placeOrder();
        payment.processPayment();
    }
}
```

### Expected Output

```text
Notification: Order placed successfully
Notification: Payment completed successfully
```

Both services reuse the same notification functionality without duplicating its implementation.

## 8. DRY vs WET

WET is an informal term used to describe unnecessary duplication in software development.

| DRY | WET |
|---|---|
| Don't Repeat Yourself | Write Everything Twice |
| Encourages code reusability | Contains repeated logic |
| Centralizes business rules | Duplicates business rules |
| Easier to maintain | Difficult to maintain |
| Reduces inconsistent behavior | Increases chances of inconsistency |
| Changes are made in fewer locations | Changes may be required in multiple locations |

## 9. Common Techniques for Implementing DRY

| Technique | Purpose |
|---|---|
| Methods | Reuse common programming logic |
| Constants | Centralize common configuration values |
| Inheritance | Reuse behavior in related classes |
| Composition | Reuse functionality through objects |
| Generics | Reuse code across different data types |
| Utility Classes | Centralize common operations |
| Configuration Files | Maintain application configuration |
| Reusable Components | Share functionality across application modules |

## Advantages

- Reduces code duplication.
- Improves code readability.
- Improves code maintainability.
- Encourages modular programming.
- Reduces inconsistencies and programming errors.
- Simplifies testing and debugging.
- Improves code reusability.
- Simplifies modifications to business logic.

## Disadvantages and Limitations

- Excessive abstraction can increase code complexity.
- Incorrectly combining unrelated logic can create unnecessary dependencies.
- Reusable components may become difficult to understand if poorly designed.
- Not every repeated line of code represents duplicated knowledge.
- Premature abstraction can make future modifications more difficult.

## Real-World Use Cases

- Tax calculation systems.
- Employee salary and bonus calculation.
- User input validation.
- Database connection management.
- Logging frameworks.
- Authentication and authorization.
- Notification services.
- E-commerce billing systems.
- File processing utilities.
- REST API response generation.

## Best Practices

- Identify repeated business logic before refactoring.
- Create reusable methods with meaningful names.
- Centralize common configuration values.
- Avoid unnecessary inheritance.
- Prefer composition when appropriate.
- Avoid creating overly generic abstractions.
- Maintain clear responsibilities for reusable components.
- Test reusable functionality independently.

## Learning Outcomes

- Understanding the DRY software development principle.
- Identifying duplicated code and business logic.
- Creating reusable methods and utility classes.
- Understanding code reusability through inheritance and composition.
- Implementing reusable generic methods.
- Improving code maintainability.
- Understanding the limitations of excessive abstraction.
- Developing modular and organized Java applications.

## Conclusion

The DRY principle is an important software development practice that focuses on eliminating unnecessary duplication of knowledge and logic.

By using reusable methods, classes, constants and components, developers can create applications that are easier to understand, maintain, test and extend.

DRY should be applied carefully to avoid unnecessary abstraction and preserve code simplicity.