package Built_in_functions;


/*
 * Program to demonstrate LocalTime in Java.
 * It retrieves the current time and creates a specific time.
 */

import java.time.LocalTime;

public class LocalTimeDemo {
    public static void main(String[] args) {

        // Gets the current time
        LocalTime time = LocalTime.now();
        System.out.println("Current Time: " + time);

        // Creates a specific time
        LocalTime specificTime = LocalTime.of(10, 30, 45);
        System.out.println("Specific Time: " + specificTime);

        // Gets individual time components
        System.out.println("Hour: " + time.getHour());
        System.out.println("Minute: " + time.getMinute());
        System.out.println("Second: " + time.getSecond());
    }
}

