
/*
 * This program finds a peak element in an integer array using Binary Search.
 * A peak element is greater than its adjacent elements, and its index is returned.
 */

import java.util.Scanner;

public class PeakElement {

    // Method to find the peak element
    public static int findPeak(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        // Perform Binary Search
        while (left < right) {

            // Calculate middle index
            int mid = left + (right - left) / 2;

            // Check whether the next element is greater
            if (arr[mid] < arr[mid + 1]) {

                // Search the right half
                left = mid + 1;
            } else {

                // Search the left half, including mid
                right = mid;
            }
        }

        // Return the peak element index
        return left;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read array size
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array size must be positive.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        // Read array elements
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Find peak element index
        int index = findPeak(arr);

        // Display peak element and its index
        System.out.println("Peak element: " + arr[index]);
        System.out.println("Peak element index: " + index);

        sc.close();
    }
}
