/*
 * Write a Java program to extract all numbers from a given
 * string using regular expressions. Display each number,
 * its starting position and the sum of all numbers.
 */

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class ExtractNumbers {

    public static void main(String[] args) {

        String text = "Ravi scored 85, Priya scored 92 and Arjun scored 75";

        // Regex to match one or more digits
        Pattern pattern = Pattern.compile("\\d+");

        // Apply the pattern to the input string
        Matcher matcher = pattern.matcher(text);

        int sum = 0;
        int count = 0;

        // find() searches for the next matching substring
        while (matcher.find()) {

            // group() returns the matched value
            String value = matcher.group();

            int number = Integer.parseInt(value);

            System.out.println("Number: " + number);
            System.out.println("Start index: " + matcher.start());
            System.out.println("End index: " + matcher.end());

            sum += number;
            count++;
        }

        System.out.println("Total Numbers: " + count);
        System.out.println("Sum: " + sum);
    }
}