package Sorting;


/*
 * This program sorts an integer array using Insertion Sort.
 * It picks one element at a time and inserts it into its correct position in the sorted portion.
 */

import java.util.Scanner;
import java.util.Arrays;

public class InsertionSort {

    // Method to perform Insertion Sort
    public static void insertionSort(int[] arr) {

        int n = arr.length;

        // Start from the second element
        for (int i = 1; i < n; i++) {

            // Store the current element
            int key = arr[i];

            // Initialize the previous index
            int j = i - 1;

            // Shift elements greater than key to the right
            while (j >= 0 && arr[j] > key) {

                arr[j + 1] = arr[j];
                j--;
            }

            // Insert the key into its correct position
            arr[j + 1] = key;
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

        // Call Insertion Sort method
        insertionSort(arr);

        // Display sorted array
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        sc.close();
    }
}
