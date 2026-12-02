/*
 * Singleton Pattern
 * Ensures that only one object of a class is created.
 */
class DatabaseConnection {

    // One shared instance
    private static DatabaseConnection instance;

    // Private constructor prevents object creation outside this class
    private DatabaseConnection() {
        System.out.println("Database connection created.");
    }

    // Provides global access to the single instance
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    void connect() {
        System.out.println("Connected to database.");
    }
}

public class SingletonPattern {
    public static void main(String[] args) {

        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();

        db1.connect();

        // Both references point to the same object
        System.out.println(db1 == db2);
    }
}