
/*
 * This program implements a custom HashMap using an array of linked lists.
 * It supports insertion, retrieval, deletion, and collision handling using separate chaining.
 */

import java.util.Scanner;
import java.util.LinkedList;

class MyHashMap {

    private static final int SIZE = 10;

    // Create an array of linked lists
    private LinkedList<Entry>[] buckets;

    // Store key-value pairs
    static class Entry {
        int key;
        String value;

        Entry(int key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    // Constructor to initialize buckets
    @SuppressWarnings("unchecked")
    public MyHashMap() {
        buckets = new LinkedList[SIZE];

        for (int i = 0; i < SIZE; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    // Calculate hash index
    private int hash(int key) {
        return Math.floorMod(key, SIZE);
    }

    // Method to insert or update a key-value pair
    public void put(int key, String value) {

        int index = hash(key);

        // Check whether the key already exists
        for (Entry entry : buckets[index]) {
            if (entry.key == key) {
                entry.value = value;
                System.out.println("Value updated successfully.");
                return;
            }
        }

        // Add new key-value pair
        buckets[index].add(new Entry(key, value));
        System.out.println("Inserted successfully.");
    }

    // Method to retrieve a value using its key
    public String get(int key) {

        int index = hash(key);

        // Search for the key in the linked list
        for (Entry entry : buckets[index]) {
            if (entry.key == key) {
                return entry.value;
            }
        }

        return null;
    }

    // Method to delete a key-value pair
    public void remove(int key) {

        int index = hash(key);

        // Find and remove the matching key
        for (Entry entry : buckets[index]) {
            if (entry.key == key) {
                buckets[index].remove(entry);
                System.out.println("Deleted successfully.");
                return;
            }
        }

        System.out.println("Key not found.");
    }

    // Method to display all key-value pairs
    public void display() {

        System.out.println("HashMap contents:");

        for (int i = 0; i < SIZE; i++) {
            for (Entry entry : buckets[i]) {
                System.out.println(
                    "Key: " + entry.key +
                    ", Value: " + entry.value
                );
            }
        }
    }
}

public class CustomHashMap {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MyHashMap map = new MyHashMap();

        int choice;

        // Display menu for HashMap operations
        do {
            System.out.println("\n1. Insert");
            System.out.println("2. Get");
            System.out.println("3. Delete");
            System.out.println("4. Display");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter key: ");
                    int key = sc.nextInt();

                    System.out.print("Enter value: ");
                    String value = sc.next();

                    map.put(key, value);
                    break;

                case 2:
                    System.out.print("Enter key to search: ");
                    int searchKey = sc.nextInt();

                    String result = map.get(searchKey);

                    if (result != null) {
                        System.out.println("Value: " + result);
                    } else {
                        System.out.println("Key not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter key to delete: ");
                    int deleteKey = sc.nextInt();

                    map.remove(deleteKey);
                    break;

                case 4:
                    map.display();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
