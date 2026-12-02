package LinerBinaryStringConcepts;


/*
 * Program: Compare StringBuffer and StringBuilder Performance
 *
 * Description:
 * This program compares the execution time of StringBuffer
 * and StringBuilder while concatenating 1 million strings.
 *
 * Both classes are mutable and provide append() methods.
 *
 * StringBuffer:
 * It is synchronized and thread-safe.
 *
 * StringBuilder:
 * It is not synchronized and is generally faster
 * in single-threaded applications.
 *
 * System.nanoTime() is used to calculate execution time.
 */

public class StringPerformanceComparison {
    public static void main(String[] args) {

        // Define the number of strings to concatenate
        int count = 1000000;

        // Create StringBuffer object
        StringBuffer buffer = new StringBuffer();

        // Record starting time for StringBuffer
        long startBuffer = System.nanoTime();

        // Append "hello" one million times using StringBuffer
        for (int i = 0; i < count; i++) {
            buffer.append("hello");
        }

        // Record ending time for StringBuffer
        long endBuffer = System.nanoTime();

        // Calculate execution time in nanoseconds
        long bufferTime = endBuffer - startBuffer;


        // Create StringBuilder object
        StringBuilder builder = new StringBuilder();

        // Record starting time for StringBuilder
        long startBuilder = System.nanoTime();

        // Append "hello" one million times using StringBuilder
        for (int i = 0; i < count; i++) {
            builder.append("hello");
        }

        // Record ending time for StringBuilder
        long endBuilder = System.nanoTime();

        // Calculate execution time in nanoseconds
        long builderTime = endBuilder - startBuilder;


        // Display the execution times
        System.out.println("Number of strings: " + count);

        System.out.println("\nStringBuffer Execution Time: "
                + bufferTime + " nanoseconds");

        System.out.println("StringBuilder Execution Time: "
                + builderTime + " nanoseconds");

        // Display the comparison result
        if (bufferTime < builderTime) {
            System.out.println("\nStringBuffer is faster in this run.");
        } else if (builderTime < bufferTime) {
            System.out.println("\nStringBuilder is faster in this run.");
        } else {
            System.out.println("\nBoth took approximately the same time.");
        }

        // Verify that both objects contain the same result
        System.out.println("\nBoth results are equal: "
                + buffer.toString().equals(builder.toString()));
    }
}

