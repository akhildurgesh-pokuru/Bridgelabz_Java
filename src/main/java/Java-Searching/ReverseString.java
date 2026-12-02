package LinerBinaryStringConcepts;


/*
 * Program: Reverse a String Using StringBuilder
 *
 * Description:
 * This program uses the StringBuilder class to reverse
 * a given string using its built-in reverse() method.
 *
 * Example:
 * Input  : hello
 * Output : olleh
 */

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read the input string from the user
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Create a StringBuilder object
        StringBuilder sb = new StringBuilder();

        // Append the original string
        sb.append(str);

        // Reverse the string using reverse() method
        sb.reverse();

        // Convert StringBuilder into String
        String reversed = sb.toString();

        // Display the reversed string
        System.out.println("Reversed String: " + reversed);

        sc.close();
    }
}

