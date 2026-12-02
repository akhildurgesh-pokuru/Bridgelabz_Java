
/*
 * This program finds the length of the longest consecutive sequence in an unsorted array.
 * It uses a HashSet to check consecutive elements efficiently.
 */

import java.util.Scanner;
import java.util.HashSet;

public class LongestConsecutiveSequence {

    // Method to find the longest consecutive sequence length
    public static int findLongest(int[] arr) {

        HashSet<Integer> set = new HashSet<>();

        // Add all elements to the HashSet
        for (int num : arr) {
            set.add(num);
        }

        int longest = 0;

        // Check each unique element
        for (int num : set) {

            // Start only if the previous element does not exist
            if (!set.contains(num - 1)) {

                int current = num;
                int count = 1;

                // Count consecutive elements
                while (current != Integer.MAX_VALUE &&
                       set.contains(current + 1)) {
                    current++;
                    count++;
                }

                // Update the longest sequence
                longest = Math.max(longest, count);
            }
        }

        return longest;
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

        // Find longest consecutive sequence
        int result = findLongest(arr);

        // Display result
        System.out.println("Longest consecutive sequence length: " + result);

        sc.close();
    }
}
