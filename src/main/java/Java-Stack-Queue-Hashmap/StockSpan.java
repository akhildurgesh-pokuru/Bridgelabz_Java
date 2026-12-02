
/*
 * This program calculates the stock span for each day using a Stack.
 * The span represents consecutive previous days having prices less than or equal to the current price.
 */

import java.util.Scanner;
import java.util.Stack;
import java.util.Arrays;

public class StockSpan {

    // Method to calculate stock spans
    public static int[] calculateSpan(int[] prices) {

        int n = prices.length;
        int[] span = new int[n];

        Stack<Integer> stack = new Stack<>();

        // Traverse each day's stock price
        for (int i = 0; i < n; i++) {

            // Remove indices with smaller or equal prices
            while (!stack.isEmpty() &&
                   prices[stack.peek()] <= prices[i]) {
                stack.pop();
            }

            // Calculate span using the previous greater price
            if (stack.isEmpty()) {
                span[i] = i + 1;
            } else {
                span[i] = i - stack.peek();
            }

            // Push current index into the stack
            stack.push(i);
        }

        return span;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read number of days
        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        int[] prices = new int[n];

        // Read stock prices
        System.out.println("Enter stock prices:");
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        // Calculate stock span
        int[] result = calculateSpan(prices);

        // Display stock prices and spans
        System.out.println("Stock Prices: " + Arrays.toString(prices));
        System.out.println("Stock Spans: " + Arrays.toString(result));

        sc.close();
    }
}
