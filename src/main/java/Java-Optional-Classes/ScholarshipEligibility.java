import java.util.*;

public class ScholarshipEligibility {

    /*
     * Evaluates scholarship eligibility using optional academic and income data.
     * Missing values are reported as incomplete records, while available
     * values are checked against the university's scholarship rules.
     */

    static class Student {
        String id, name;
        int semester;
        OptionalDouble cgpa, attendance;
        Optional<Double> income;

        Student(String id, String name, int semester,
                Double cgpa, Double attendance, Double income) {
            this.id = id;
            this.name = name;
            this.semester = semester;
            this.cgpa = cgpa == null
                ? OptionalDouble.empty() : OptionalDouble.of(cgpa);
            this.attendance = attendance == null
                ? OptionalDouble.empty() : OptionalDouble.of(attendance);
            this.income = Optional.ofNullable(income);
        }
    }

    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
            new Student("S101", "Rahul", 6, 9.2, 92.0, 300000.0),
            new Student("S102", "Priya", 6, 8.1, 95.0, 250000.0),
            new Student("S103", "Arjun", 6, 9.0, null, 200000.0),
            new Student("S104", "Sneha", 6, 8.9, 90.0, 600000.0),
            new Student("S105", "Kiran", 6, null, 90.0, 300000.0)
        );

        students.forEach(s -> {
            if ((s.cgpa.isPresent() &&
                 (s.cgpa.getAsDouble() < 0 || s.cgpa.getAsDouble() > 10)) ||
                (s.attendance.isPresent() &&
                 (s.attendance.getAsDouble() < 0 || s.attendance.getAsDouble() > 100)) ||
                (s.income.isPresent() && s.income.get() < 0)) {
                throw new IllegalArgumentException("Invalid student data: " + s.id);
            }
        });

        System.out.println("========== SCHOLARSHIP EVALUATION ==========");

        students.forEach(s -> {
            System.out.println("\nStudent: " + s.name);

            // Check completeness before evaluating eligibility.
            if (!s.cgpa.isPresent()) {
                System.out.println("Result: RECORD INCOMPLETE");
                System.out.println("Reason: CGPA unavailable");
                return;
            }

            if (!s.attendance.isPresent()) {
                System.out.println("Result: RECORD INCOMPLETE");
                System.out.println("Reason: Attendance information unavailable");
                return;
            }

            if (!s.income.isPresent()) {
                System.out.println("Result: RECORD INCOMPLETE");
                System.out.println("Reason: Family income unavailable");
                return;
            }

            double cgpa = s.cgpa.orElse(0);
            double attendance = s.attendance.orElse(0);
            double income = s.income.orElse(0.0);

            // filter() checks the three scholarship conditions.
            boolean eligible = Optional.of(s)
                .filter(st -> cgpa >= 8.5)
                .filter(st -> attendance >= 85)
                .filter(st -> income < 500000)
                .isPresent();

            System.out.println("CGPA: " + cgpa);
            System.out.println("Attendance: " + attendance + "%");
            System.out.println("Annual Income: " + income);

            if (eligible) {
                System.out.println("Result: SCHOLARSHIP ELIGIBLE");
            } else {
                System.out.println("Result: NOT ELIGIBLE");

                if (cgpa < 8.5) {
                    System.out.println("Reason: CGPA below 8.5");
                } else if (attendance < 85) {
                    System.out.println("Reason: Attendance below 85%");
                } else {
                    System.out.println("Reason: Family income exceeds eligibility limit");
                }
            }
        });
    }
}