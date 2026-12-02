import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

/*
 * Validates a passenger's journey using multiple connecting trains.
 * Checks station continuity and connection waiting time, then calculates
 * total train duration, waiting duration, and total journey duration.
 */
public class RailwayJourneyPlanner {

    static class Train {
        String number;
        String name;
        String from;
        String to;
        LocalDateTime departure;
        LocalDateTime arrival;

        Train(String number, String name, String from, String to,
              LocalDateTime departure, LocalDateTime arrival) {
            this.number = number;
            this.name = name;
            this.from = from;
            this.to = to;
            this.departure = departure;
            this.arrival = arrival;
        }
    }

    static DateTimeFormatter format =
            DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Passenger Name: ");
            String passenger = sc.nextLine();

            System.out.print("Source Station: ");
            String source = sc.nextLine();

            System.out.print("Destination Station: ");
            String destination = sc.nextLine();

            System.out.print("Journey Date (yyyy-MM-dd): ");
            LocalDate journeyDate = LocalDate.parse(sc.nextLine());

            if (passenger.trim().isEmpty() ||
                source.trim().isEmpty() ||
                destination.trim().isEmpty()) {
                throw new IllegalArgumentException("Passenger and station details are required.");
            }

            System.out.print("Number of Trains (1-10): ");
            int count = Integer.parseInt(sc.nextLine());

            if (count < 1 || count > 10) {
                throw new IllegalArgumentException("Enter between 1 and 10 trains.");
            }

            List<Train> trains = new ArrayList<>();
            Set<String> trainNumbers = new HashSet<>();

            for (int i = 0; i < count; i++) {
                System.out.println("\nTrain " + (i + 1));

                System.out.print("Train Number: ");
                String number = sc.nextLine();

                System.out.print("Train Name: ");
                String name = sc.nextLine();

                System.out.print("Departure Station: ");
                String from = sc.nextLine();

                System.out.print("Arrival Station: ");
                String to = sc.nextLine();

                System.out.print("Departure Date-Time (yyyy-MM-ddTHH:mm): ");
                LocalDateTime departure =
                        LocalDateTime.parse(sc.nextLine());

                System.out.print("Arrival Date-Time (yyyy-MM-ddTHH:mm): ");
                LocalDateTime arrival =
                        LocalDateTime.parse(sc.nextLine());

                if (!trainNumbers.add(number)) {
                    throw new IllegalArgumentException("Duplicate train number: " + number);
                }

                if (name.trim().isEmpty() || from.trim().isEmpty() ||
                    to.trim().isEmpty()) {
                    throw new IllegalArgumentException("Train details cannot be empty.");
                }

                if (!arrival.isAfter(departure)) {
                    throw new IllegalArgumentException(
                        "Train arrival must be after departure.");
                }

                trains.add(new Train(number, name, from, to, departure, arrival));
            }

            // Sort trains by departure time.
            trains.sort(Comparator.comparing(t -> t.departure));

            Duration totalTrainTime = Duration.ZERO;
            Duration totalWaitingTime = Duration.ZERO;

            boolean valid = true;
            String reason = "";

            // The first train must start from the passenger's source.
            if (!trains.get(0).from.equalsIgnoreCase(source)) {
                valid = false;
                reason = "First train does not start from the requested source.";
            }

            // Check every connection.
            for (int i = 0; valid && i < trains.size(); i++) {
                Train current = trains.get(i);

                totalTrainTime = totalTrainTime.plus(
                        Duration.between(current.departure, current.arrival));

                if (i > 0) {
                    Train previous = trains.get(i - 1);

                    if (!previous.to.equalsIgnoreCase(current.from)) {
                        valid = false;
                        reason = "Station continuity is invalid.";
                        break;
                    }

                    Duration waiting =
                            Duration.between(previous.arrival, current.departure);

                    if (waiting.compareTo(Duration.ofMinutes(30)) < 0 ||
                        waiting.compareTo(Duration.ofHours(6)) > 0) {
                        valid = false;
                        reason = "Connection gap must be between 30 minutes and 6 hours.";
                        break;
                    }

                    totalWaitingTime = totalWaitingTime.plus(waiting);
                }
            }

            // The final train must reach the requested destination.
            if (valid &&
                !trains.get(trains.size() - 1).to.equalsIgnoreCase(destination)) {
                valid = false;
                reason = "Final train does not reach the requested destination.";
            }

            System.out.println("\n========== JOURNEY ITINERARY ==========");
            System.out.println("Passenger: " + passenger);
            System.out.println("Source: " + source);
            System.out.println("Destination: " + destination);

            if (!valid) {
                System.out.println("Journey Status: INVALID");
                System.out.println("Reason: " + reason);
            } else {
                System.out.println("Journey Status: VALID");

                for (int i = 0; i < trains.size(); i++) {
                    Train t = trains.get(i);

                    System.out.println("\nTrain " + (i + 1) + ": " +
                            t.name + " (" + t.number + ")");

                    System.out.println(t.from + " -> " + t.to);
                    System.out.println("Departure: " +
                            t.departure.format(format));
                    System.out.println("Arrival: " +
                            t.arrival.format(format));

                    Duration trainDuration =
                            Duration.between(t.departure, t.arrival);

                    System.out.println("Train Duration: " +
                            trainDuration.toHours() + " Hours " +
                            trainDuration.toMinutesPart() + " Minutes");

                    if (i < trains.size() - 1) {
                        Duration waiting = Duration.between(
                                t.arrival, trains.get(i + 1).departure);

                        System.out.println("Waiting at " + t.to + ": " +
                                waiting.toHours() + " Hours " +
                                waiting.toMinutesPart() + " Minutes");
                    }
                }

                Duration totalJourney =
                        totalTrainTime.plus(totalWaitingTime);

                System.out.println("\nTotal Train Duration: " +
                        totalTrainTime.toHours() + " Hours");

                System.out.println("Total Waiting Time: " +
                        totalWaitingTime.toHours() + " Hours");

                System.out.println("Total Journey Duration: " +
                        totalJourney.toHours() + " Hours");

                System.out.println("Journey Status: COMPLETED");
            }

            System.out.println("\n=======================================");

        } catch (DateTimeException e) {
            System.out.println("Invalid date or time: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}