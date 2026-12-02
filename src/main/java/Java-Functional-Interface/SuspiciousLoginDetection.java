import java.time.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class SuspiciousLoginDetection {

    /*
     * Detects suspicious login patterns for multiple users.
     * Checks failed attempts, location changes, and device changes
     * within their specified time windows.
     */

    static class LoginRecord {
        String loginId, userId, ip, location, status, device;
        LocalDateTime time;

        LoginRecord(String loginId, String userId, String ip,
                    LocalDateTime time, String location,
                    String status, String device) {
            this.loginId = loginId;
            this.userId = userId;
            this.ip = ip;
            this.time = time;
            this.location = location;
            this.status = status;
            this.device = device;
        }
    }

    @FunctionalInterface
    interface LoginAnalyzer {
        List<String> analyze(List<LoginRecord> records);
    }

    public static void main(String[] args) {

        List<LoginRecord> records = Arrays.asList(
            new LoginRecord("L1", "U101", "1.1.1.1",
                LocalDateTime.parse("2026-12-02T10:00"), "Chennai", "FAILED", "D1"),
            new LoginRecord("L2", "U101", "1.1.1.1",
                LocalDateTime.parse("2026-12-02T10:02"), "Chennai", "FAILED", "D1"),
            new LoginRecord("L3", "U101", "1.1.1.1",
                LocalDateTime.parse("2026-12-02T10:04"), "Chennai", "FAILED", "D1"),
            new LoginRecord("L4", "U101", "1.1.1.1",
                LocalDateTime.parse("2026-12-02T10:06"), "Chennai", "FAILED", "D1"),
            new LoginRecord("L5", "U104", "2.2.2.2",
                LocalDateTime.parse("2026-12-02T11:00"), "Chennai", "SUCCESS", "D2"),
            new LoginRecord("L6", "U104", "3.3.3.3",
                LocalDateTime.parse("2026-12-02T11:04"), "London", "SUCCESS", "D2"),
            new LoginRecord("L7", "U108", "4.4.4.4",
                LocalDateTime.parse("2026-12-02T12:00"), "Delhi", "SUCCESS", "D1"),
            new LoginRecord("L8", "U108", "4.4.4.4",
                LocalDateTime.parse("2026-12-02T12:05"), "Delhi", "SUCCESS", "D2"),
            new LoginRecord("L9", "U108", "4.4.4.4",
                LocalDateTime.parse("2026-12-02T12:10"), "Delhi", "SUCCESS", "D3")
        );

        Predicate<LoginRecord> failed =
            r -> r.status.equalsIgnoreCase("FAILED");

        BiPredicate<LoginRecord, LoginRecord> differentLocations =
            (a, b) -> a.userId.equals(b.userId) &&
                      !a.location.equalsIgnoreCase(b.location) &&
                      a.status.equals("SUCCESS") &&
                      b.status.equals("SUCCESS") &&
                      Duration.between(a.time, b.time).abs()
                              .compareTo(Duration.ofMinutes(5)) <= 0;

        // Group records by user and sort each user's records by time.
        Map<String, List<LoginRecord>> byUser =
            records.stream().collect(Collectors.groupingBy(r -> r.userId));

        Set<String> suspiciousUsers = new LinkedHashSet<>();
        Map<String, Set<String>> reasons = new LinkedHashMap<>();

        byUser.forEach((user, list) -> {
            list.sort(Comparator.comparing(r -> r.time));

            // Rule 1: More than three failed attempts in any 10-minute window.
            for (int i = 0; i < list.size(); i++) {
                final LocalDateTime start = list.get(i).time;

                long failedCount = list.stream()
                    .filter(failed)
                    .filter(r -> !r.time.isBefore(start))
                    .filter(r -> !r.time.isAfter(start.plusMinutes(10)))
                    .count();

                if (failedCount > 3) {
                    reasons.computeIfAbsent(user, k -> new LinkedHashSet<>())
                           .add("Multiple Failed Login Attempts");
                    break;
                }
            }

            // Rule 2: Successful logins from different locations within 5 minutes.
            boolean locationAlert = false;

            for (int i = 0; i < list.size(); i++) {
                for (int j = i + 1; j < list.size(); j++) {
                    if (differentLocations.test(list.get(i), list.get(j))) {
                        locationAlert = true;
                    }
                }
            }

            if (locationAlert) {
                reasons.computeIfAbsent(user, k -> new LinkedHashSet<>())
                       .add("Multiple Geographic Logins");
            }

            // Rule 3: More than two different devices within 15 minutes.
            for (int i = 0; i < list.size(); i++) {
                LocalDateTime start = list.get(i).time;

                Set<String> devices = list.stream()
                    .filter(r -> !r.time.isBefore(start))
                    .filter(r -> !r.time.isAfter(start.plusMinutes(15)))
                    .map(r -> r.device)
                    .collect(Collectors.toSet());

                if (devices.size() > 2) {
                    reasons.computeIfAbsent(user, k -> new LinkedHashSet<>())
                           .add("Multiple Device Usage");
                    break;
                }
            }
        });

        Function<List<LoginRecord>, Set<String>> collectSuspiciousUsers =
            list -> reasons.keySet().stream()
                    .collect(Collectors.toCollection(LinkedHashSet::new));

        suspiciousUsers.addAll(collectSuspiciousUsers.apply(records));

        System.out.println("========== SECURITY REPORT ==========");

        suspiciousUsers.forEach(user -> {
            System.out.println("\nSecurity Alert: " + user);
            reasons.get(user).forEach(reason ->
                System.out.println("Reason: " + reason));
        });
    }
}