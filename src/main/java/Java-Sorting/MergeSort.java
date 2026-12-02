package Sorting;


/*
 * This program sorts an integer array using Merge Sort.
 * It divides the array into smaller parts, sorts them recursively, and merges them.
 */

import java.util.Scanner;
import java.util.Arrays;

public class MergeSort {

    // Method to divide and sort the array
    public static void mergeSort(int[] arr, int left, int right) {

        // Continue if the array has more than one element
        if (left < right) {

            // Find the middle index
            int mid = left + (right - left) / 2;

            // Sort the left half
            mergeSort(arr, left, mid);

            // Sort the right half
            mergeSort(arr, mid + 1, right);

            // Merge the two sorted halves
            merge(arr, left, mid, right);
        }
    }

    // Method to merge two sorted subarrays
    public static void merge(int[] arr, int left, int mid, int right) {

        // Find sizes of the two subarrays
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Create temporary arrays
        int[] L = new int[n1];
        int[] R = new int[n2];

        // Copy elements into the left temporary array
        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }

        // Copy elements into the right temporary array
        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        // Initialize indexes for both arrays and original array
        int i = 0, j = 0, k = left;

        // Compare and merge elements in sorted order
        while (i < n1 && j < n2) {

            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements from the left array
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        // Copy remaining elements from the right array
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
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

        // Call Merge Sort method
        mergeSort(arr, 0, n - 1);

        // Display sorted array
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        sc.close();
    }
}
