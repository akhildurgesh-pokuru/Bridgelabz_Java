/*
 * Demonstrates the use of a custom annotation.
 * DeveloperInfo is applied to the StudentManagement class
 * to store project-related information.
 */

@DeveloperInfo(
    developer = "Rahul",
    project = "Student Management System",
    version = "2.0"
)

public class StudentManagement {

    public void display() {
        System.out.println("Student Management System Running");
    }
}