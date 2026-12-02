package Sorting;


/*
 * This program sorts an integer array using Heap Sort.
 * It builds a max heap and repeatedly moves the largest element to the end of the array.
 */

import java.util.Scanner;
import java.util.Arrays;

public class HeapSort {

    // Method to maintain the Max Heap property
    public static void heapify(int[] arr, int n, int i) {

        int largest = i;

        // Calculate left and right child indices
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        // Check whether the left child is greater
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        // Check whether the right child is greater
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        // Swap if the largest element is not the root
        if (largest != i) {

            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            // Recursively heapify the affected subtree
            heapify(arr, n, largest);
        }
    }

    // Method to perform Heap Sort
    public static void heapSort(int[] arr) {

        int n = arr.length;

        // Build a Max Heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // Extract elements one by one from the heap
        for (int i = n - 1; i > 0; i--) {

            // Move the largest element to the end
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            // Restore the Max Heap property
            heapify(arr, i, 0);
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

        // Call Heap Sort method
        heapSort(arr);

        // Display sorted array
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        sc.close();
    }
}
