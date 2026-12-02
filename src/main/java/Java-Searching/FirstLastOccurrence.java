
/*
 * This program finds the first and last occurrence of a target element in a sorted array.
 * It uses two Binary Search operations and returns -1 if the target is not found.
 */

import java.util.Scanner;

public class FirstLastOccurrence {

    // Method to find the first occurrence
    public static int findFirst(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;
        int result = -1;

        // Perform Binary Search
        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {

                // Store the current index
                result = mid;

                // Continue searching in the left half
                right = mid - 1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    // Method to find the last occurrence
    public static int findLast(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;
        int result = -1;

        // Perform Binary Search
        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {

                // Store the current index
                result = mid;

                // Continue searching in the right half
                left = mid + 1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read array size
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Array size cannot be negative.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        // Read sorted array elements
        System.out.println("Enter sorted array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Read target element
        System.out.print("Enter target element: ");
        int target = sc.nextInt();

        // Find first and last occurrences
        int first = findFirst(arr, target);
        int last = findLast(arr, target);

        // Display the results
        if (first != -1) {
            System.out.println("First occurrence index: " + first);
            System.out.println("Last occurrence index: " + last);
        } else {
            System.out.println("Element not found.");
            System.out.println("First occurrence: -1");
            System.out.println("Last occurrence: -1");
        }

        sc.close();
    }
}
