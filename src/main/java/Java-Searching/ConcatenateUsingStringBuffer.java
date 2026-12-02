package LinerBinaryStringConcepts;


/*
 * Program: Concatenate Strings Using StringBuffer
 *
 * Description:
 * This program concatenates all the strings present
 * in a string array using the StringBuffer class.
 *
 * StringBuffer is mutable, so it allows efficient
 * modification of strings without creating new objects
 * for every concatenation.
 *
 * Example:
 * Input  : {"Hello", " ", "World", "!"}
 * Output : Hello World!
 */

public class StringBufferConcatenation {
    public static void main(String[] args) {

        // Declare and initialize an array of strings
        String[] arr = {"Hello", " ", "World", "!"};

        // Create a StringBuffer object
        StringBuffer sb = new StringBuffer();

        // Iterate through each string in the array
        for (int i = 0; i < arr.length; i++) {

            // Append each string to StringBuffer
            sb.append(arr[i]);
        }

        // Convert StringBuffer into String
        String result = sb.toString();

        // Display the concatenated string
        System.out.println("Concatenated String: " + result);
    }
}
