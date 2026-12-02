
/*
 * This program searches for a specific word in an array of sentences using Linear Search.
 * It returns the first sentence containing the word, or "Not Found" if no match exists.
 */

import java.util.Scanner;

public class SearchWordInSentences {

    // Method to search for a word in the sentences
    public static String searchWord(String[] sentences, String word) {

        // Traverse each sentence
        for (int i = 0; i < sentences.length; i++) {

            // Check whether the sentence contains the word
            if (sentences[i].contains(word)) {
                return sentences[i];
            }
        }

        // Return Not Found if the word does not exist
        return "Not Found";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read the number of sentences
        System.out.print("Enter number of sentences: ");
        int n = Integer.parseInt(sc.nextLine());

        String[] sentences = new String[n];

        // Read sentences from the user
        System.out.println("Enter the sentences:");
        for (int i = 0; i < n; i++) {
            sentences[i] = sc.nextLine();
        }

        // Read the word to search
        System.out.print("Enter the word to search: ");
        String word = sc.nextLine();

        // Call the search method
        String result = searchWord(sentences, word);

        // Display the result
        System.out.println("Result: " + result);

        sc.close();
    }
}
