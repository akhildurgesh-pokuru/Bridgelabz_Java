
/*
 * Demonstrates the @SuppressWarnings annotation.
 * It tells the compiler to suppress selected warnings
 * for the annotated code.
 */

import java.util.*;

public class SuppressWarningsExample {

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {

        // Raw type causes an unchecked warning in normal code.
        List list = new ArrayList();

        list.add("Java");
        list.add("Python");
        list.add("Spring Boot");

        // Type casting is performed here.
        List<String> languages = list;

        for (String language : languages) {
            System.out.println(language);
        }
    }
}