
/*
 * This program finds the first negative number in an integer array using Linear Search.
 * It returns the index of the first negative number, or -1 if no negative number exists.
 */

import java.util.Scanner;

public class FirstNegativeNumber {

    // Method to find the first negative number
    public static int findFirstNegative(int[] arr) {

        // Traverse the array from the beginning
        for (int i = 0; i < arr.length; i++) {

            // Check whether the current element is negative
            if (arr[i] < 0) {
                return i;
            }
        }

        // Return -1 if no negative number is found
        return -1;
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

        // Call the search method
        int result = findFirstNegative(arr);

        // Display the result
        if (result != -1) {
            System.out.println("First negative number: " + arr[result]);
            System.out.println("Index: " + result);
        } else {
            System.out.println("No negative number found.");
        }

        sc.close();
    }
}
