/*
 * Write a Java program to validate an email address and
 * an Indian mobile number using the Java Regex API.
 * Display whether the given inputs are valid or invalid.
 */

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class ValidationEmail {

    public static void main(String[] args) {

        String email = "ravi@gmail.com";
        String phone = "9876543210";

        // Define regex patterns
        String emailRegex = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";
        String phoneRegex = "[6-9][0-9]{9}";

        // Compile the regular expressions
        Pattern emailPattern = Pattern.compile(emailRegex);
        Pattern phonePattern = Pattern.compile(phoneRegex);

        // Create Matcher objects
        Matcher emailMatcher = emailPattern.matcher(email);
        Matcher phoneMatcher = phonePattern.matcher(phone);

        // matches() checks the entire input string
        if (emailMatcher.matches()) {
            System.out.println("Valid Email");
        } else {
            System.out.println("Invalid Email");
        }

        if (phoneMatcher.matches()) {
            System.out.println("Valid Mobile Number");
        } else {
            System.out.println("Invalid Mobile Number");
        }
    }
}