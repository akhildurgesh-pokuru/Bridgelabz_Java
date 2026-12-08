import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class GsonExample {

    public static void main(String[] args) {

        Student student = new Student(101, "Ravi", 85);

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        // Serialization: Java object to JSON

        String json = gson.toJson(student);

        System.out.println("JSON Data:");
        System.out.println(json);

        // Writing JSON into a file

        try (FileWriter writer = new FileWriter("student.json")) {

            gson.toJson(student, writer);

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // Deserialization: JSON to Java object

        try (FileReader reader = new FileReader("student.json")) {

            Student s = gson.fromJson(reader, Student.class);

            System.out.println("Student Details:");
            System.out.println(s.getId());
            System.out.println(s.getName());
            System.out.println(s.getMarks());

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}