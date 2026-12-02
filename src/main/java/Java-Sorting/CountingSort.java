package Sorting;


/*
 * This program sorts an integer array using Counting Sort.
 * It counts the frequency of each element and reconstructs the sorted array.
 */

import java.util.Scanner;
import java.util.Arrays;

public class CountingSort {

    // Method to perform Counting Sort
    public static void countingSort(int[] arr) {

        // Handle an empty array
        if (arr.length == 0) {
            return;
        }

        // Find minimum and maximum elements
        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Create count array based on the value range
        int[] count = new int[max - min + 1];

        // Count the frequency of each element
        for (int i = 0; i < arr.length; i++) {
            count[arr[i] - min]++;
        }

        // Reconstruct the original array in sorted order
        int index = 0;

        for (int i = 0; i < count.length; i++) {

            // Insert each element according to its frequency
            while (count[i] > 0) {
                arr[index] = i + min;
                index++;
                count[i]--;
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read array size
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Read array elements
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Display original array
        System.out.println("Original Array: " + Arrays.toString(arr));

        // Call Counting Sort method
        countingSort(arr);

        // Display sorted array
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        sc.close();
    }
}

