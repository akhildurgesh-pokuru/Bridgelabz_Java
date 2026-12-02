
/*
 * This program finds the starting petrol pump for completing a circular tour.
 * It uses a queue to simulate the tour and checks whether the available petrol is sufficient.
 */

import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;

public class CircularTour {

    // Method to find the starting petrol pump
    public static int findStartingPoint(int[] petrol, int[] distance) {

        int n = petrol.length;

        Queue<Integer> queue = new LinkedList<>();

        // Add all petrol pump indices to the queue
        for (int i = 0; i < n; i++) {
            queue.offer(i);
        }

        int start = 0;
        int current = 0;
        int balance = 0;
        int total = 0;

        // Calculate the total petrol surplus
        for (int i = 0; i < n; i++) {
            total += petrol[i] - distance[i];
        }

        // Tour is impossible if total petrol is insufficient
        if (total < 0) {
            return -1;
        }

        // Simulate the circular tour
        while (!queue.isEmpty()) {

            int index = queue.poll();

            // Update available petrol
            balance += petrol[index] - distance[index];

            current++;

            // Reset the starting point if petrol becomes negative
            if (balance < 0) {
                start = index + 1;
                balance = 0;
                current = 0;
            }
        }

        // Return starting pump index
        return start;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read number of petrol pumps
        System.out.print("Enter number of petrol pumps: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Number of pumps must be positive.");
            sc.close();
            return;
        }

        int[] petrol = new int[n];
        int[] distance = new int[n];

        // Read petrol and distance values
        for (int i = 0; i < n; i++) {
            System.out.print("Enter petrol and distance for pump " + i + ": ");
            petrol[i] = sc.nextInt();
            distance[i] = sc.nextInt();

            if (petrol[i] < 0 || distance[i] < 0) {
                System.out.println("Values cannot be negative.");
                sc.close();
                return;
            }
        }

        // Find the starting point
        int result = findStartingPoint(petrol, distance);

        // Display result
        if (result == -1) {
            System.out.println("Circular tour is not possible.");
        } else {
            System.out.println("Starting petrol pump index: " + result);
        }

        sc.close();
    }
}
