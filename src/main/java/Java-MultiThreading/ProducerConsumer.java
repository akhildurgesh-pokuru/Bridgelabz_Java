/*
 * Producer-Consumer Problem
 * The producer generates integer tasks and stores them in a shared queue.
 * The consumer retrieves and processes tasks using thread synchronization.
 */

import java.util.LinkedList;
import java.util.Queue;

// Shared resource used by producer and consumer
class SharedQueue {

    private Queue<Integer> queue = new LinkedList<>();

    // Maximum number of tasks that can be stored
    private final int capacity = 3;

    // Add a task to the shared queue
    public synchronized void produce(int task) {

        // Wait if the queue is full
        while (queue.size() == capacity) {
            try {
                System.out.println("Queue is full. Producer is waiting.");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        // Add the task to the queue
        queue.add(task);

        System.out.println("Produced Task: " + task);

        // Notify the consumer that a task is available
        notifyAll();
    }

    // Remove a task from the shared queue
    public synchronized Integer consume() {

        // Wait if the queue is empty
        while (queue.isEmpty()) {
            try {
                System.out.println("Queue is empty. Consumer is waiting.");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
        }

        // Retrieve and remove the first task
        int task = queue.poll();

        System.out.println("Consumed Task: " + task);

        // Notify the producer that space is available
        notifyAll();

        return task;
    }
}

// Producer thread generates tasks
class Producer implements Runnable {

    private SharedQueue sharedQueue;

    Producer(SharedQueue sharedQueue) {
        this.sharedQueue = sharedQueue;
    }

    public void run() {

        try {

            // Generate five tasks
            for (int i = 1; i <= 5; i++) {

                sharedQueue.produce(i);

                // Simulate time taken to generate a task
                Thread.sleep(500);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Producer interrupted.");
        }
    }
}

// Consumer thread processes tasks
class Consumer implements Runnable {

    private SharedQueue sharedQueue;

    Consumer(SharedQueue sharedQueue) {
        this.sharedQueue = sharedQueue;
    }

    public void run() {

        try {

            // Consume five tasks
            for (int i = 1; i <= 5; i++) {

                Integer task = sharedQueue.consume();

                if (task == null) {
                    return;
                }

                // Simulate task processing
                System.out.println("Processing Task: " + task);

                Thread.sleep(1000);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Consumer interrupted.");
        }
    }
}

public class ProducerConsumer {

    public static void main(String[] args) {

        // Create one shared queue
        SharedQueue sharedQueue = new SharedQueue();

        // Create producer and consumer threads
        Thread producerThread = new Thread(
                new Producer(sharedQueue)
        );

        Thread consumerThread = new Thread(
                new Consumer(sharedQueue)
        );

        // Start both threads
        producerThread.start();
        consumerThread.start();

        try {

            // Wait until both threads complete
            producerThread.join();
            consumerThread.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted.");
        }

        System.out.println("All tasks completed.");
    }
}