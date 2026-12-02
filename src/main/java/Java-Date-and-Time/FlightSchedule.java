import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/*
 * Calculates the actual arrival time of an international flight.
 * Converts the arrival instant into the destination's time zone,
 * correctly handling date changes and daylight-saving transitions.
 */
public class FlightSchedule {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Flight Number: ");
            String flightNo = sc.nextLine();

            System.out.print("Departure City: ");
            String fromCity = sc.nextLine();

            System.out.print("Departure Zone ID: ");
            String fromZone = sc.nextLine();

            System.out.print("Departure Date (yyyy-MM-dd): ");
            LocalDate date = LocalDate.parse(sc.nextLine());

            System.out.print("Departure Time (HH:mm): ");
            LocalTime time = LocalTime.parse(sc.nextLine());

            System.out.print("Destination City: ");
            String toCity = sc.nextLine();

            System.out.print("Destination Zone ID: ");
            String toZone = sc.nextLine();

            System.out.print("Flight Duration Hours: ");
            long hours = Long.parseLong(sc.nextLine());

            System.out.print("Flight Duration Minutes: ");
            long minutes = Long.parseLong(sc.nextLine());

            long totalMinutes = hours * 60 + minutes;

            if (flightNo.trim().isEmpty() ||
                fromCity.trim().isEmpty() ||
                toCity.trim().isEmpty()) {
                throw new IllegalArgumentException("Flight details cannot be empty.");
            }

            if (totalMinutes < 30 || totalMinutes > 1440) {
                throw new IllegalArgumentException(
                    "Flight duration must be between 30 minutes and 24 hours.");
            }

            // Validate and create the time zones.
            ZoneId departureZone = ZoneId.of(fromZone);
            ZoneId destinationZone = ZoneId.of(toZone);

            // Convert local departure date and time into a zoned date-time.
            ZonedDateTime departure = ZonedDateTime.of(
                date, time, departureZone);

            // Calculate actual elapsed time using the instant.
            Instant arrivalInstant = departure.toInstant()
                    .plus(Duration.ofMinutes(totalMinutes));

            // Convert the arrival instant into the destination's time zone.
            ZonedDateTime arrival = arrivalInstant.atZone(destinationZone);

            DateTimeFormatter dateFormat =
                    DateTimeFormatter.ofPattern("dd MMMM yyyy");

            DateTimeFormatter timeFormat =
                    DateTimeFormatter.ofPattern("hh:mm a");

            System.out.println("\n========== FLIGHT DETAILS ==========");
            System.out.println("Flight Number: " + flightNo);

            System.out.println("\nDeparture:");
            System.out.println("City: " + fromCity);
            System.out.println("Date: " + departure.format(dateFormat));
            System.out.println("Time: " + departure.format(timeFormat));
            System.out.println("Time Zone: " + departureZone);

            System.out.println("\nArrival:");
            System.out.println("City: " + toCity);
            System.out.println("Date: " + arrival.format(dateFormat));
            System.out.println("Time: " + arrival.format(timeFormat));
            System.out.println("Time Zone: " + destinationZone);

            System.out.println("\nFlight Duration: " + hours +
                    " Hours " + minutes + " Minutes");

            if (arrival.toLocalDate().isAfter(departure.toLocalDate())) {
                System.out.println("Arrival Status: NEXT DAY");
            } else {
                System.out.println("Arrival Status: SAME DAY");
            }

        } catch (DateTimeException e) {
            System.out.println("Invalid date, time, or time zone: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Enter valid numeric values.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}