import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

/*
 * Manages employee meetings and detects overlapping time slots.
 * Meetings that touch at an endpoint are allowed, and the schedule
 * is sorted before calculating free working hours.
 */
public class MeetingScheduler {

    static class Meeting {
        String title;
        LocalDateTime start;
        LocalDateTime end;

        Meeting(String title, LocalDateTime start, LocalDateTime end) {
            this.title = title;
            this.start = start;
            this.end = end;
        }
    }

    static DateTimeFormatter timeFormat =
            DateTimeFormatter.ofPattern("HH:mm");

    // Two meetings overlap if each begins before the other one ends.
    static boolean isConflict(Meeting a, Meeting b) {
        return a.start.isBefore(b.end) &&
               b.start.isBefore(a.end);
    }

    static void displayFreeSlots(List<Meeting> meetings, LocalDate date) {
        LocalDateTime workStart = date.atTime(9, 0);
        LocalDateTime workEnd = date.atTime(18, 0);

        LocalDateTime current = workStart;

        System.out.println("\nFree Time Slots:");

        for (Meeting meeting : meetings) {

            if (current.isBefore(meeting.start)) {
                System.out.println(
                    current.format(timeFormat) + " - " +
                    meeting.start.format(timeFormat));
            }

            if (meeting.end.isAfter(current)) {
                current = meeting.end;
            }
        }

        if (current.isBefore(workEnd)) {
            System.out.println(
                current.format(timeFormat) + " - " +
                workEnd.format(timeFormat));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Employee ID: ");
            String employeeId = sc.nextLine();

            System.out.print("Employee Name: ");
            String employeeName = sc.nextLine();

            System.out.print("Meeting Date (yyyy-MM-dd): ");
            LocalDate date = LocalDate.parse(sc.nextLine());

            if (employeeId.trim().isEmpty() ||
                employeeName.trim().isEmpty()) {
                throw new IllegalArgumentException("Employee details cannot be empty.");
            }

            List<Meeting> meetings = new ArrayList<>();

            System.out.print("Number of existing meetings (0-20): ");
            int count = Integer.parseInt(sc.nextLine());

            if (count < 0 || count > 20) {
                throw new IllegalArgumentException("Meeting count must be between 0 and 20.");
            }

            for (int i = 0; i < count; i++) {
                System.out.println("\nExisting Meeting " + (i + 1));

                System.out.print("Title: ");
                String title = sc.nextLine();

                System.out.print("Start Time (HH:mm): ");
                LocalTime start = LocalTime.parse(sc.nextLine());

                System.out.print("End Time (HH:mm): ");
                LocalTime end = LocalTime.parse(sc.nextLine());

                LocalDateTime startDateTime = date.atTime(start);
                LocalDateTime endDateTime = date.atTime(end);

                validateMeeting(title, startDateTime, endDateTime);
                meetings.add(new Meeting(title, startDateTime, endDateTime));
            }

            System.out.println("\nNew Meeting Details");

            System.out.print("Title: ");
            String newTitle = sc.nextLine();

            System.out.print("Start Time (HH:mm): ");
            LocalTime newStart = LocalTime.parse(sc.nextLine());

            System.out.print("End Time (HH:mm): ");
            LocalTime newEnd = LocalTime.parse(sc.nextLine());

            Meeting requested = new Meeting(
                newTitle, date.atTime(newStart), date.atTime(newEnd));

            validateMeeting(requested.title, requested.start, requested.end);

            List<Meeting> conflicts = new ArrayList<>();

            // Find every conflict, not just the first one.
            for (Meeting meeting : meetings) {
                if (isConflict(meeting, requested)) {
                    conflicts.add(meeting);
                }
            }

            System.out.println("\n========== MEETING SCHEDULER ==========");
            System.out.println("Employee: " + employeeName);
            System.out.println("Employee ID: " + employeeId);
            System.out.println("Date: " + date);

            if (!conflicts.isEmpty()) {
                System.out.println("Status: CONFLICT DETECTED");

                for (Meeting meeting : conflicts) {
                    System.out.println("\nConflicting Meeting: " + meeting.title);
                    System.out.println("Time: " +
                            meeting.start.format(timeFormat) + " - " +
                            meeting.end.format(timeFormat));
                }

                System.out.println("\nMeeting cannot be booked.");

            } else {
                meetings.add(requested);
                System.out.println("Status: MEETING BOOKED");
            }

            // Sort meetings chronologically.
            meetings.sort(Comparator.comparing(m -> m.start));

            System.out.println("\nComplete Meeting Schedule:");

            Duration totalDuration = Duration.ZERO;

            for (Meeting meeting : meetings) {
                Duration duration =
                        Duration.between(meeting.start, meeting.end);

                totalDuration = totalDuration.plus(duration);

                System.out.println(meeting.title + " : " +
                        meeting.start.format(timeFormat) + " - " +
                        meeting.end.format(timeFormat));
            }

            System.out.println("\nTotal Meeting Duration: " +
                    totalDuration.toHours() + " Hours " +
                    totalDuration.toMinutesPart() + " Minutes");

            displayFreeSlots(meetings, date);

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

    static void validateMeeting(String title,
                                LocalDateTime start,
                                LocalDateTime end) {

        if (title.trim().isEmpty()) {
            throw new IllegalArgumentException("Meeting title cannot be empty.");
        }

        if (!end.isAfter(start)) {
            throw new IllegalArgumentException("End time must be after start time.");
        }

        Duration duration = Duration.between(start, end);

        if (duration.compareTo(Duration.ofMinutes(15)) < 0 ||
            duration.compareTo(Duration.ofHours(8)) > 0) {
            throw new IllegalArgumentException(
                "Meeting duration must be between 15 minutes and 8 hours.");
        }

        LocalTime workStart = LocalTime.of(9, 0);
        LocalTime workEnd = LocalTime.of(18, 0);

        if (start.toLocalTime().isBefore(workStart) ||
            end.toLocalTime().isAfter(workEnd)) {
            throw new IllegalArgumentException(
                "Meetings must be between 09:00 and 18:00.");
        }
    }
}