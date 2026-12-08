import com.opencsv.bean.CsvToBeanBuilder;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.List;

public class CSVToJSON {

    public static void main(String[] args) {

        try (
            FileReader reader = new FileReader("employees.csv");
            FileWriter writer = new FileWriter("employees.json")
        ) {

            // Convert CSV records into Employee objects

            List<Employee> employees =
                    new CsvToBeanBuilder<Employee>(reader)
                            .withType(Employee.class)
                            .build()
                            .parse();

            // Display Employee objects

            for (Employee e : employees) {
                System.out.println(
                        e.getId() + " " +
                        e.getName() + " " +
                        e.getSalary()
                );
            }

            // Convert Employee objects into JSON

            Gson gson = new GsonBuilder()
                    .setPrettyPrinting()
                    .create();

            gson.toJson(employees, writer);

            System.out.println("CSV converted to JSON successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}