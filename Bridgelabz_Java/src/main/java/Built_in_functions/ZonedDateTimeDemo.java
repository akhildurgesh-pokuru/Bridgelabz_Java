package Built_in_functions;


/*
 * Program to demonstrate ZonedDateTime in Java.
 * It displays date, time and timezone information.
 */

import java.time.ZonedDateTime;
import java.time.ZoneId;

public class ZonedDateTimeDemo {
    public static void main(String[] args) {

        // Gets current date and time with system timezone
        ZonedDateTime current = ZonedDateTime.now();
        System.out.println("Current Zoned DateTime: " + current);

        // Gets date and time in a specific timezone
        ZonedDateTime indiaTime =
                ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));

        System.out.println("India Time: " + indiaTime);

        // Gets date and time in another timezone
        ZonedDateTime londonTime =
                ZonedDateTime.now(ZoneId.of("Europe/London"));

        System.out.println("London Time: " + londonTime);
    }
}

