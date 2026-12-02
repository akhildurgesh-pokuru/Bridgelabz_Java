/*
 * Reads custom annotation information at runtime.
 * Reflection is used to access the annotation values
 * applied to the StudentManagement class.
 */

public class CustomAnnotationExample {

    public static void main(String[] args) {

        // Get the class information.
        Class<StudentManagement> obj = StudentManagement.class;

        // Check whether the annotation is present.
        if (obj.isAnnotationPresent(DeveloperInfo.class)) {

            // Retrieve the annotation.
            DeveloperInfo info =
                obj.getAnnotation(DeveloperInfo.class);

            // Display annotation values.
            System.out.println("Developer: " + info.developer());
            System.out.println("Project: " + info.project());
            System.out.println("Version: " + info.version());
        }

        StudentManagement student = new StudentManagement();
        student.display();
    }
}