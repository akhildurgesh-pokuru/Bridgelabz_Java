
/*
 * This program searches for a target element in a sorted 2D matrix using Binary Search.
 * It treats the matrix as a flattened 1D array and returns true if the target is found.
 */

import java.util.Scanner;

public class SearchIn2DMatrix {

    // Method to search for target in a 2D matrix
    public static boolean searchMatrix(int[][] matrix, int target) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        // Treat the matrix as a flattened 1D array
        int left = 0;
        int right = rows * cols - 1;

        // Perform Binary Search
        while (left <= right) {

            // Calculate middle index
            int mid = left + (right - left) / 2;

            // Convert 1D index into 2D row and column
            int row = mid / cols;
            int col = mid % cols;

            // Check whether the middle element matches target
            if (matrix[row][col] == target) {
                return true;
            } else if (matrix[row][col] > target) {

                // Search the left half
                right = mid - 1;
            } else {

                // Search the right half
                left = mid + 1;
            }
        }

        // Return false if the target is not found
        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read number of rows and columns
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        if (rows <= 0 || cols <= 0) {
            System.out.println("Rows and columns must be positive.");
            sc.close();
            return;
        }

        int[][] matrix = new int[rows][cols];

        // Read matrix elements
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Read target value
        System.out.print("Enter target value: ");
        int target = sc.nextInt();

        // Search for target value
        boolean result = searchMatrix(matrix, target);

        // Display search result
        if (result) {
            System.out.println("Target found: true");
        } else {
            System.out.println("Target found: false");
        }

        sc.close();
    }
}
