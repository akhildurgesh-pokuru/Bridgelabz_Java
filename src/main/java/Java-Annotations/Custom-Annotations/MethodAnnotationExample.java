/*
 * Reads method-level custom annotations using reflection.
 * It displays the message only for methods that contain
 * the LogExecution annotation.
 */

import java.lang.reflect.*;

public class MethodAnnotationExample {

    public static void main(String[] args) throws Exception {

        BankService service = new BankService();

        // Get all methods of BankService.
        Method[] methods = BankService.class.getDeclaredMethods();

        for (Method method : methods) {

            // Check whether the method has our custom annotation.
            if (method.isAnnotationPresent(LogExecution.class)) {

                LogExecution log =
                    method.getAnnotation(LogExecution.class);

                System.out.println("Log: " + log.message());

                // Execute the annotated method.
                method.invoke(service);

                System.out.println("---------------------");
            }
        }
    }
}