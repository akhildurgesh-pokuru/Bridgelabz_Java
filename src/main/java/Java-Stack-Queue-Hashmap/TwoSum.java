
/*
 * This program finds two indices whose corresponding array elements add up to a target sum.
 * It uses a HashMap to store previously visited elements and their indices.
 */

import java.util.Scanner;
import java.util.HashMap;
import java.util.Arrays;

public class TwoSum {

    // Method to find two indices with the given target sum
    public static int[] findTwoSum(int[] arr, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Traverse the array
        for (int i = 0; i < arr.length; i++) {

            // Calculate the required complement
            int complement = target - arr[i];

            // Check whether the complement exists
            if (map.containsKey(complement)) {

                // Return the two indices
                return new int[] {map.get(complement), i};
            }

            // Store current element and its index
            map.put(arr[i], i);
        }

        // Return -1 if no valid pair exists
        return new int[] {-1, -1};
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

        // Read target sum
        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        // Find the two indices
        int[] result = findTwoSum(arr, target);

        // Display result
        if (result[0] != -1) {
            System.out.println("Indices: " + result[0] + ", " + result[1]);

            System.out.println("Elements: " +
                    arr[result[0]] + " + " + arr[result[1]]);
        } else {
            System.out.println("No valid pair found.");
        }

        sc.close();
    }
}
