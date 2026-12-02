/*
 * Demonstrates the @SafeVarargs annotation.
 * It is used with eligible methods that accept variable arguments
 * to suppress warnings related to generic varargs.
 */

import java.util.*;

public class SafeVarargsExample {

    @SafeVarargs
    static <T> void display(T... values) {

        // Read and display each supplied value.
        for (T value : values) {
            System.out.println(value);
        }
    }

    public static void main(String[] args) {

        display("Java", "Python", "C++");

        display(10, 20, 30);
    }
}