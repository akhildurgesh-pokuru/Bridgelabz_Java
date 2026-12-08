/*
 * Write a Java program to remove special characters,
 * remove unnecessary spaces and mask mobile numbers
 * using regular expressions and replaceAll().
 */

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class ReplaceStrings {

    public static void main(String[] args) {

        String text = "Hello@@   Ravi!!   Welcome##   to Java";

        // Remove all characters except letters, digits and spaces
        String cleanedText = text.replaceAll("[^a-zA-Z0-9 ]", "");

        // Replace multiple spaces with a single space
        cleanedText = cleanedText.replaceAll("\\s+", " ");

        System.out.println("Original Text: " + text);
        System.out.println("Cleaned Text: " + cleanedText);

        String message = "Contact Ravi: 9876543210, Priya: 8765432109";

        // Pattern to identify 10-digit mobile numbers
        Pattern pattern = Pattern.compile("\\b[6-9]\\d{9}\\b");

        Matcher matcher = pattern.matcher(message);

        // Replace every matched mobile number
        String maskedMessage = matcher.replaceAll("XXXXXXXXXX");

        System.out.println("Original Message: " + message);
        System.out.println("Masked Message: " + maskedMessage);
    }
}