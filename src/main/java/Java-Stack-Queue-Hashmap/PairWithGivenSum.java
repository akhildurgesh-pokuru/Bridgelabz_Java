
/*
 * This program checks whether a pair of elements has a given target sum.
 * It uses a HashMap to efficiently find the required complement of each element.
 */

import java.util.Scanner;
import java.util.HashMap;

public class PairWithGivenSum {

    // Method to find a pair with the given sum
    public static boolean findPair(int[] arr, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Traverse the array
        for (int i = 0; i < arr.length; i++) {

            // Calculate the required complement
            int complement = target - arr[i];

            // Check whether the complement exists
            if (map.containsKey(complement)) {
                System.out.println("Pair found: " +
                        complement + " and " + arr[i]);
                return true;
            }

            // Store the current element
            map.put(arr[i], i);
        }

        return false;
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

        // Check whether the pair exists
        boolean result = findPair(arr, target);

        // Display result
        if (!result) {
            System.out.println("No pair found.");
        }

        sc.close();
    }
}
