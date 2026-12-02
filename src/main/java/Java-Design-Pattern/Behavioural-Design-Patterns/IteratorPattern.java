/*
 * Iterator Pattern
 * Provides sequential access to collection elements
 * without exposing the internal collection structure.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorPattern {
    public static void main(String[] args) {

        List<String> students = new ArrayList<>();

        students.add("Rahul");
        students.add("Priya");
        students.add("John");

        // Get iterator for the collection
        Iterator<String> iterator = students.iterator();

        // Access elements one by one
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}