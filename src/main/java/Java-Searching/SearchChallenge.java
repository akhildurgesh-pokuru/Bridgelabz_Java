
/*
 * This program finds the first missing positive integer using Linear Search.
 * It also sorts a copy of the array and uses Binary Search to find a target element's index.
 */

import java.util.Scanner;
import java.util.Arrays;

public class SearchChallenge {

    // Method to find the first missing positive integer
    public static int findFirstMissingPositive(int[] arr) {

        int n = arr.length;

        // Create a boolean array to track positive numbers
        boolean[] present = new boolean[n + 1];

        // Mark positive numbers within the range 1 to n
        for (int i = 0; i < n; i++) {
            if (arr[i] > 0 && arr[i] <= n) {
                present[arr[i]] = true;
            }
        }

        // Find the first positive number that is missing
        for (int i = 1; i <= n; i++) {
            if (!present[i]) {
                return i;
            }
        }

        // Return n + 1 if all positive numbers are present
        return n + 1;
    }

    // Method to perform Binary Search
    public static int binarySearch(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;

        // Perform Binary Search
        while (left <= right) {

            int mid = left + (right - left) / 2;

            // Check whether the middle element matches target
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {

                // Search the right half
                left = mid + 1;
            } else {

                // Search the left half
                right = mid - 1;
            }
        }

        // Return -1 if target is not found
        return -1;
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

        // Read array elements
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Find first missing positive using Linear Search
        int missing = findFirstMissingPositive(arr);

        System.out.println("First missing positive integer: " + missing);

        // Create a copy to preserve the original array
        int[] sortedArr = Arrays.copyOf(arr, arr.length);

        // Sort the copied array before Binary Search
        Arrays.sort(sortedArr);

        // Read target element
        System.out.print("Enter target element: ");
        int target = sc.nextInt();

        // Search for target in the sorted array
        int index = binarySearch(sortedArr, target);

        // Display sorted array
        System.out.println("Sorted array: " + Arrays.toString(sortedArr));

        // Display Binary Search result
        if (index != -1) {
            System.out.println("Target found at index: " + index);
        } else {
            System.out.println("Target not found. Index: -1");
        }

        sc.close();
    }
}
