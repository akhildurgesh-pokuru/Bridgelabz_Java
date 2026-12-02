
/*
 * This program implements a Queue using two Stacks.
 * It performs enqueue and dequeue operations using the FIFO principle.
 */

import java.util.Scanner;
import java.util.Stack;

public class QueueUsingStacks {

    Stack<Integer> stack1 = new Stack<>();
    Stack<Integer> stack2 = new Stack<>();

    // Method to insert an element into the queue
    public void enqueue(int value) {
        stack1.push(value);
        System.out.println(value + " inserted into queue.");
    }

    // Method to remove an element from the queue
    public int dequeue() {

        // Transfer elements if the second stack is empty
        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }

        // Check whether the queue is empty
        if (stack2.isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }

        return stack2.pop();
    }

    // Method to display queue elements
    public void display() {

        if (stack1.isEmpty() && stack2.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.print("Queue elements: ");

        // Display elements from the second stack
        for (int i = stack2.size() - 1; i >= 0; i--) {
            System.out.print(stack2.get(i) + " ");
        }

        // Display elements from the first stack
        for (int i = 0; i < stack1.size(); i++) {
            System.out.print(stack1.get(i) + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        QueueUsingStacks queue = new QueueUsingStacks();

        int choice;

        // Display menu for queue operations
        do {
            System.out.println("\n1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Display");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter element: ");
                    int value = sc.nextInt();
                    queue.enqueue(value);
                    break;

                case 2:
                    int removed = queue.dequeue();

                    if (removed != -1) {
                        System.out.println("Removed element: " + removed);
                    }
                    break;

                case 3:
                    queue.display();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}
