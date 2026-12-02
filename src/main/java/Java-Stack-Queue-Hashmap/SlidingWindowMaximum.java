
/*
 * This program finds the maximum element in every sliding window of size k.
 * It uses a Deque to efficiently maintain the indices of useful elements.
 */

import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Arrays;

public class SlidingWindowMaximum {

    // Method to find maximum elements in sliding windows
    public static int[] findMaximum(int[] arr, int k) {

        int n = arr.length;

        // Store the maximum of each window
        int[] result = new int[n - k + 1];

        Deque<Integer> deque = new ArrayDeque<>();

        // Traverse the array
        for (int i = 0; i < n; i++) {

            // Remove indices outside the current window
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            // Remove smaller elements from the back
            while (!deque.isEmpty() &&
                   arr[deque.peekLast()] <= arr[i]) {
                deque.pollLast();
            }

            // Add current index
            deque.offerLast(i);

            // Store maximum after the first window is formed
            if (i >= k - 1) {
                result[i - k + 1] = arr[deque.peekFirst()];
            }
        }

        return result;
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

        // Read window size
        System.out.print("Enter window size: ");
        int k = sc.nextInt();

        if (k <= 0 || k > n) {
            System.out.println("Invalid window size.");
            sc.close();
            return;
        }

        // Find sliding window maximums
        int[] result = findMaximum(arr, k);

        // Display results
        System.out.println("Original Array: " + Arrays.toString(arr));
        System.out.println("Window Maximums: " + Arrays.toString(result));

        sc.close();
    }
}
