package LinerBinaryStringConcepts;


/*
 * Program: Remove Duplicate Characters Using StringBuilder
 *
 * Description:
 * This program removes duplicate characters from a given
 * string while maintaining the original order of characters.
 *
 * HashSet is used to identify duplicate characters.
 * StringBuilder is used to store the unique characters.
 *
 * Example:
 * Input  : programming
 * Output : progamin
 */

import java.util.Scanner;
import java.util.HashSet;

public class RemoveDuplicates {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read the input string
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Create StringBuilder to store unique characters
        StringBuilder sb = new StringBuilder();

        // Create HashSet to track already visited characters
        HashSet<Character> set = new HashSet<>();

        // Iterate through each character of the string
        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            // Check whether the character is already present
            if (!set.contains(ch)) {

                // Append the character if it is not a duplicate
                sb.append(ch);

                // Add the character to HashSet
                set.add(ch);
            }
        }

        // Display the string without duplicate characters
        System.out.println("String after removing duplicates: " + sb);

        sc.close();
    }
}
