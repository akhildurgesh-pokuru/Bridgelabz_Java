package Sorting;


/*
 * This program sorts an integer array using Selection Sort.
 * It repeatedly finds the smallest element from the unsorted portion and places it in the correct position.
 */

import java.util.Scanner;
import java.util.Arrays;

public class SelectionSort {

    // Method to perform Selection Sort
    public static void selectionSort(int[] arr) {

        int n = arr.length;

        // Traverse the array
        for (int i = 0; i < n - 1; i++) {

            // Assume the current element is the minimum
            int minIndex = i;

            // Find the smallest element in the unsorted portion
            for (int j = i + 1; j < n; j++) {

                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Swap the minimum element with the current element
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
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

        // Call Selection Sort method
        selectionSort(arr);

        // Display sorted array
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        sc.close();
    }
}

