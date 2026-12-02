
/*
 * This program finds the index of the smallest element in a rotated sorted array using Binary Search.
 * It returns the rotation point index and the smallest element in the array.
 */

import java.util.Scanner;

public class RotationPoint {

    // Method to find the rotation point
    public static int findRotationPoint(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        // Perform Binary Search
        while (left < right) {

            // Calculate middle index
            int mid = left + (right - left) / 2;

            // Smallest element is in the right half
            if (arr[mid] > arr[right]) {
                left = mid + 1;
            } else {

                // Smallest element is in the left half or at mid
                right = mid;
            }
        }

        // Return the index of the smallest element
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

        // Read rotated sorted array elements
        System.out.println("Enter rotated sorted array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Find rotation point
        int index = findRotationPoint(arr);

        // Display the result
        System.out.println("Rotation point index: " + index);
        System.out.println("Smallest element: " + arr[index]);

        sc.close();
    }
}
