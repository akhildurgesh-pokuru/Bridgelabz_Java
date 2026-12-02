
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

/*
 * This program calculates employee leave days excluding weekends and company holidays.
 * It checks leave balance and approves or rejects the employee's leave request.
 */

public class EmployeeLeaveManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Employee ID: ");
            String empId = sc.nextLine().trim();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter Leave Type (CASUAL/SICK/EARNED): ");
            String leaveType = sc.nextLine().trim().toUpperCase();

            if (empId.isEmpty() || name.isEmpty()) {
                throw new IllegalArgumentException(
                    "Employee details cannot be empty");
            }

            if (!Arrays.asList("CASUAL", "SICK", "EARNED")
                    .contains(leaveType)) {
                throw new IllegalArgumentException("Invalid leave type");
            }

            System.out.print("Enter Leave Start Date (yyyy-MM-dd): ");
            LocalDate startDate = LocalDate.parse(sc.nextLine());

            System.out.print("Enter Leave End Date (yyyy-MM-dd): ");
            LocalDate endDate = LocalDate.parse(sc.nextLine());

            System.out.print("Enter Current Leave Balance: ");
            int balance = Integer.parseInt(sc.nextLine());

            // Validate leave details
            if (balance < 0) {
                throw new IllegalArgumentException(
                    "Leave balance cannot be negative");
            }

            if (endDate.isBefore(startDate)) {
                throw new IllegalArgumentException(
                    "Start date must be before or equal to end date");
            }

            long calendarDays =
                    ChronoUnit.DAYS.between(startDate, endDate) + 1;

            if (calendarDays > 60) {
                throw new IllegalArgumentException(
                    "Leave period cannot exceed 60 days");
            }

            // Store holidays in a Set to avoid duplicate dates
            Set<LocalDate> holidays = new HashSet<>();

            System.out.print("Enter Number of Company Holidays: ");
            int holidayCount = Integer.parseInt(sc.nextLine());

            if (holidayCount < 0 || holidayCount > 20) {
                throw new IllegalArgumentException(
                    "Maximum 20 holidays are allowed");
            }

            for (int i = 1; i <= holidayCount; i++) {

                System.out.print("Enter Holiday " + i + " (yyyy-MM-dd): ");

                LocalDate holiday = LocalDate.parse(sc.nextLine());

                holidays.add(holiday);
            }

            int workingDays = 0;

            List<String> excludedDates = new ArrayList<>();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy");

            // Check every date in the inclusive leave period
            for (LocalDate date = startDate;
                 !date.isAfter(endDate);
                 date = date.plusDays(1)) {

                boolean isHoliday = holidays.contains(date);

                boolean isWeekend =
                        date.getDayOfWeek() == DayOfWeek.SATURDAY ||
                        date.getDayOfWeek() == DayOfWeek.SUNDAY;

                // Exclude each date only once
                if (isHoliday || isWeekend) {

                    String reason = "";

                    if (isHoliday && isWeekend) {
                        reason = "Company Holiday + " +
                                date.getDayOfWeek();
                    } else if (isHoliday) {
                        reason = "Company Holiday";
                    } else {
                        reason = date.getDayOfWeek().toString();
                    }

                    excludedDates.add(
                            date.format(formatter) + " : " + reason);

                } else {
                    workingDays++;
                }
            }

            // Check leave balance
            boolean approved = workingDays <= balance;

            int remainingBalance = approved
                    ? balance - workingDays
                    : balance;

            DateTimeFormatter dateFormat =
                    DateTimeFormatter.ofPattern("dd MMMM yyyy");

            // Display leave report
            System.out.println("\n========== LEAVE REPORT ==========");

            System.out.println("Employee ID: " + empId);
            System.out.println("Employee Name: " + name);
            System.out.println("Leave Type: " + leaveType);

            System.out.println("Start Date: "
                    + startDate.format(dateFormat));

            System.out.println("End Date: "
                    + endDate.format(dateFormat));

            System.out.println("Total Calendar Days: " + calendarDays);

            System.out.println("Working Days: " + workingDays);

            System.out.println("\nExcluded Dates:");

            if (excludedDates.isEmpty()) {
                System.out.println("No excluded dates");
            } else {
                for (String excluded : excludedDates) {
                    System.out.println(excluded);
                }
            }

            System.out.println("\nLeave Balance Before: "
                    + balance + " Days");

            System.out.println("Leave Deducted: "
                    + (approved ? workingDays : 0) + " Days");

            System.out.println("Leave Balance After: "
                    + remainingBalance + " Days");

            System.out.println("Leave Status: "
                    + (approved ? "APPROVED" : "REJECTED"));

            System.out.println("==================================");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
