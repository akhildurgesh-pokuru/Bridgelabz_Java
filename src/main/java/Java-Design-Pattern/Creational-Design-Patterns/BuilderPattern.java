/*
 * Builder Pattern
 * Constructs a complex object step by step.
 * Useful when an object has many optional properties.
 */
class User {

    private String name;
    private int age;
    private String email;

    private User(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.email = builder.email;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Email: " + email);
    }

    static class Builder {

        private String name;
        private int age;
        private String email;

        Builder setName(String name) {
            this.name = name;
            return this;
        }

        Builder setAge(int age) {
            this.age = age;
            return this;
        }

        Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        User build() {
            return new User(this);
        }
    }
}

public class BuilderPattern {
    public static void main(String[] args) {

        User user = new User.Builder()
                .setName("Akhil")
                .setAge(22)
                .setEmail("akhil@gmail.com")
                .build();

        user.display();
    }
}