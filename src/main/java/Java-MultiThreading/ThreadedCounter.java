/*
 * Simple Threaded Counter
 * Multiple threads count from 1 to the given limit.
 * Synchronization ensures that numbers are printed in the correct order.
 */

import java.util.Scanner;

class SharedCounter {

    private int count = 1;
    private final int limit;

    SharedCounter(int limit) {
        this.limit = limit;
    }

    // Synchronized method ensures only one thread accesses it at a time
    public synchronized void printNumbers(int start, int end, String threadName) {

        while (count <= limit) {

            // Wait until the counter reaches this thread's starting number
            while (count <= limit && count < start) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            // Print only the numbers assigned to this thread
            while (count <= limit && count <= end) {

                System.out.println(threadName + " : " + count);

                count++;

                // Notify other waiting threads that the count has changed
                notifyAll();
            }

            // Allow other threads to execute
            notifyAll();

            // If this thread has completed its range, it can return
            if (count > end) {
                return;
            }
        }
    }
}

class CounterTask implements Runnable {

    private SharedCounter counter;
    private int start;
    private int end;
    private String threadName;

    CounterTask(SharedCounter counter, int start, int end,
                String threadName) {

        this.counter = counter;
        this.start = start;
        this.end = end;
        this.threadName = threadName;
    }

    public void run() {
        counter.printNumbers(start, end, threadName);
    }
}

public class ThreadedCounter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            // Get the counting limit from the user
            System.out.print("Enter counting limit: ");
            int limit = sc.nextInt();

            if (limit <= 0) {
                System.out.println("Please enter a positive integer.");
                return;
            }

            // Create a shared counter object
            SharedCounter counter = new SharedCounter(limit);

            // Divide the range among three threads
            int numberOfThreads = 3;
            int range = (limit + numberOfThreads - 1) / numberOfThreads;

            Thread[] threads = new Thread[numberOfThreads];

            for (int i = 0; i < numberOfThreads; i++) {

                int start = i * range + 1;
                int end = Math.min((i + 1) * range, limit);

                // Avoid creating threads with empty ranges
                if (start > limit) {
                    break;
                }

                CounterTask task = new CounterTask(
                        counter, start, end, "Thread-" + (i + 1)
                );

                threads[i] = new Thread(task);

                threads[i].start();
            }

            // Wait until all threads finish execution
            for (Thread thread : threads) {
                if (thread != null) {
                    thread.join();
                }
            }

            System.out.println("Counting completed successfully.");

        } catch (java.util.InputMismatchException e) {

            System.out.println("Invalid input! Please enter an integer.");

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted.");

        } finally {
            sc.close();
        }
    }
}