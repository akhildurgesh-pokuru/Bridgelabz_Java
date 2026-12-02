
/*
 * This program sorts a stack in ascending order using recursion.
 * It recursively removes elements and inserts them back in their correct positions.
 */

import java.util.Scanner;
import java.util.Stack;

public class SortStackRecursion {

    // Method to insert an element into its correct position
    public static void sortedInsert(Stack<Integer> stack, int value) {

        // Insert the element if the stack is empty or top is smaller
        if (stack.isEmpty() || stack.peek() <= value) {
            stack.push(value);
            return;
        }

        // Remove the top element temporarily
        int temp = stack.pop();

        // Recursively insert the given value
        sortedInsert(stack, value);

        // Push the removed element back
        stack.push(temp);
    }

    // Method to sort the stack recursively
    public static void sortStack(Stack<Integer> stack) {

        // Base condition
        if (stack.isEmpty()) {
            return;
        }

        // Remove the top element
        int value = stack.pop();

        // Sort the remaining stack
        sortStack(stack);

        // Insert the removed element in sorted order
        sortedInsert(stack, value);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        // Read number of elements
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        // Read stack elements
        System.out.println("Enter stack elements:");
        for (int i = 0; i < n; i++) {
            stack.push(sc.nextInt());
        }

        // Display original stack
        System.out.println("Original Stack: " + stack);

        // Sort the stack
        sortStack(stack);

        // Display sorted stack
        System.out.println("Sorted Stack: " + stack);

        sc.close();
    }
}
