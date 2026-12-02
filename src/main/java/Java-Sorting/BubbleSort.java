package Sorting;


/*
 * This program sorts an integer array using Bubble Sort.
 * It repeatedly compares adjacent elements and swaps them if they are in the wrong order.
 */

import java.util.Scanner;
import java.util.Arrays;

public class BubbleSort {

    // Method to perform Bubble Sort
    public static void bubbleSort(int[] arr) {

        int n = arr.length;

        // Repeat the process for all elements
        for (int i = 0; i < n - 1; i++) {

            // Track whether any swapping occurs
            boolean swapped = false;

            // Compare adjacent elements
            for (int j = 0; j < n - i - 1; j++) {

                // Swap elements if they are in the wrong order
                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            // Stop if the array is already sorted
            if (!swapped) {
                break;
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

        // Call Bubble Sort method
        bubbleSort(arr);

        // Display sorted array
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        sc.close();
    }
}

