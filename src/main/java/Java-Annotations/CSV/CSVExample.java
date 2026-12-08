import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class CSVExample {

    public static void main(String[] args) {

        try (
            CSVReader reader = new CSVReader(
                    new FileReader("students.csv"));

            CSVWriter writer = new CSVWriter(
                    new FileWriter("filtered.csv"))
        ) {

            String[] header = reader.readNext();

            writer.writeNext(header, false);

            String[] row;

            while ((row = reader.readNext()) != null) {

                int id = Integer.parseInt(row[0]);
                String name = row[1];
                int marks = Integer.parseInt(row[2]);

                System.out.println(id + " " + name + " " + marks);

                if (marks > 80) {
                    writer.writeNext(row, false);
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}