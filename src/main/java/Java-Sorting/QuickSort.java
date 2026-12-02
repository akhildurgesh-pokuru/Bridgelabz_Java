package Sorting;


/*
 * This program sorts an integer array using Quick Sort.
 * It selects a pivot element and partitions the array around the pivot recursively.
 */

import java.util.Scanner;
import java.util.Arrays;

public class QuickSort {

    // Method to partition the array using the last element as pivot
    public static int partition(int[] arr, int low, int high) {

        // Select the last element as pivot
        int pivot = arr[high];

        // Initialize the smaller element index
        int i = low - 1;

        // Compare each element with the pivot
        for (int j = low; j < high; j++) {

            // Move smaller elements to the left side
            if (arr[j] <= pivot) {

                i++;

                // Swap elements
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Place pivot in its correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        // Return the pivot index
        return i + 1;
    }

    // Method to perform Quick Sort recursively
    public static void quickSort(int[] arr, int low, int high) {

        // Continue if there are at least two elements
        if (low < high) {

            // Find the partition index
            int pi = partition(arr, low, high);

            // Sort the left subarray
            quickSort(arr, low, pi - 1);

            // Sort the right subarray
            quickSort(arr, pi + 1, high);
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

        // Call Quick Sort method
        quickSort(arr, 0, n - 1);

        // Display sorted array
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        sc.close();
    }
}

