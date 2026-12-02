
/*
 * This program finds all subarrays whose sum is equal to zero.
 * It uses a HashMap to store previous prefix sums and identify zero-sum subarrays.
 */

import java.util.Scanner;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

public class ZeroSumSubarrays {

    // Method to find all zero-sum subarrays
    public static void findSubarrays(int[] arr) {

        HashMap<Integer, List<Integer>> map = new HashMap<>();

        int sum = 0;
        int count = 0;

        // Store prefix sum zero at index -1
        map.put(0, new ArrayList<>());
        map.get(0).add(-1);

        // Traverse the array
        for (int i = 0; i < arr.length; i++) {

            // Calculate cumulative sum
            sum += arr[i];

            // Check whether the prefix sum already exists
            if (map.containsKey(sum)) {

                // Print all subarrays with zero sum
                for (int start : map.get(sum)) {
                    System.out.println(
                        "Subarray found from index " +
                        (start + 1) + " to " + i
                    );
                    count++;
                }
            }

            // Store current prefix sum and index
            map.putIfAbsent(sum, new ArrayList<>());
            map.get(sum).add(i);
        }

        // Display total number of subarrays
        if (count == 0) {
            System.out.println("No zero-sum subarrays found.");
        } else {
            System.out.println("Total zero-sum subarrays: " + count);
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

        // Find zero-sum subarrays
        findSubarrays(arr);

        sc.close();
    }
}
