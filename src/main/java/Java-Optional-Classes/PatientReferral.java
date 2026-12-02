import java.util.*;
import java.util.stream.*;

public class PatientReferral {

    /*
     * Finds a suitable specialist at the patient's preferred hospital first.
     * If none is available, it searches nearby branches and selects the
     * best specialist based on distance, experience, and consultation fee.
     */

    static class PatientNotFoundException extends RuntimeException {
        PatientNotFoundException(String message) {
            super(message);
        }
    }

    static class MedicalRecord {
        String recommendedSpecialization;

        MedicalRecord(String specialization) {
            recommendedSpecialization = specialization;
        }
    }

    static class Patient {
        String id, name, specialization, preferredBranch, insurance;
        double maximumDistance;
        Optional<MedicalRecord> records;

        Patient(String id, String name, String specialization,
                String preferredBranch, double maximumDistance,
                String insurance, MedicalRecord record) {
            this.id = id;
            this.name = name;
            this.specialization = specialization;
            this.preferredBranch = preferredBranch;
            this.maximumDistance = maximumDistance;
            this.insurance = insurance;
            this.records = Optional.ofNullable(record);
        }
    }

    static class Specialist {
        String id, name, specialization, branch;
        int experience, slot;
        double fee, distance;
        boolean available;
        Set<String> insurers;

        Specialist(String id, String name, String specialization,
                   String branch, int experience, double fee,
                   double distance, boolean available,
                   int slot, Set<String> insurers) {
            this.id = id;
            this.name = name;
            this.specialization = specialization;
            this.branch = branch;
            this.experience = experience;
            this.fee = fee;
            this.distance = distance;
            this.available = available;
            this.slot = slot;
            this.insurers = insurers;
        }
    }

    static class PatientRepository {
        List<Patient> patients;

        PatientRepository(List<Patient> patients) {
            this.patients = patients;
        }

        Optional<Patient> findById(String id) {
            return patients.stream()
                .filter(p -> p.id.equals(id))
                .findFirst();
        }
    }

    static class SpecialistResolver {
        List<Specialist> specialists;

        SpecialistResolver(List<Specialist> specialists) {
            this.specialists = specialists;
        }

        Optional<Specialist> resolve(Patient p) {

            String required = p.records
                .map(r -> r.recommendedSpecialization)
                .orElse(p.specialization);

            // Check preferred branch first.
            Optional<Specialist> preferred = specialists.stream()
                .filter(s -> s.branch.equals(p.preferredBranch))
                .filter(s -> suitable(s, p, required))
                .findFirst();

            // Alternative search is performed only if preferred branch fails.
            return preferred.orElseGet(() ->
                specialists.stream()
                    .filter(s -> !s.branch.equals(p.preferredBranch))
                    .filter(s -> s.distance <= p.maximumDistance)
                    .filter(s -> suitable(s, p, required))
                    .sorted(Comparator
                        .comparingDouble((Specialist s) -> s.distance)
                        .thenComparing(
                            Comparator.comparingInt(
                                (Specialist s) -> s.experience).reversed())
                        .thenComparingDouble(s -> s.fee))
                    .findFirst()
                    .orElse(null)
            ) == null
                ? Optional.empty()
                : Optional.of(
                    preferred.orElseGet(() ->
                        specialists.stream()
                            .filter(s -> !s.branch.equals(p.preferredBranch))
                            .filter(s -> s.distance <= p.maximumDistance)
                            .filter(s -> suitable(s, p, required))
                            .sorted(Comparator
                                .comparingDouble((Specialist s) -> s.distance)
                                .thenComparing(
                                    Comparator.comparingInt(
                                        (Specialist s) -> s.experience).reversed())
                                .thenComparingDouble(s -> s.fee))
                            .findFirst().get())
                );
        }

        boolean suitable(Specialist s, Patient p, String required) {
            return s.specialization.equalsIgnoreCase(required) &&
                s.available &&
                s.slot > 0 &&
                s.insurers.contains(p.insurance);
        }
    }

    public static void main(String[] args) {

        List<Patient> patients = Arrays.asList(
            new Patient("P101", "Rahul", "CARDIOLOGY",
                "B101", 30, "ABC", new MedicalRecord("CARDIOLOGY")),
            new Patient("P102", "Priya", "ORTHOPEDICS",
                "B101", 40, "XYZ", null)
        );

        Set<String> insurers1 =
            new HashSet<>(Arrays.asList("ABC", "XYZ"));

        Set<String> insurers2 =
            new HashSet<>(Arrays.asList("ABC"));

        List<Specialist> specialists = Arrays.asList(
            new Specialist("S101", "Dr. Kumar", "CARDIOLOGY",
                "B101", 10, 1000, 0, false, 0, insurers1),
            new Specialist("S102", "Dr. Meera", "CARDIOLOGY",
                "B102", 15, 1500, 20, true, 5, insurers1),
            new Specialist("S103", "Dr. Ravi", "ORTHOPEDICS",
                "B103", 12, 1200, 25, true, 3, insurers2)
        );

        PatientRepository repository = new PatientRepository(patients);
        SpecialistResolver resolver = new SpecialistResolver(specialists);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient ID: ");
        String id = sc.nextLine();

        try {
            Patient patient = repository.findById(id)
                .orElseThrow(() ->
                    new PatientNotFoundException("Patient not found."));

            Optional<Specialist> specialist = resolver.resolve(patient);

            // map() transforms a specialist into an appointment summary.
            Optional<String> summary = specialist.map(s ->
                "Specialist: " + s.name +
                "\nBranch: " + s.branch +
                "\nSpecialization: " + s.specialization +
                "\nExperience: " + s.experience + " Years" +
                "\nFee: " + s.fee +
                "\nAppointment Slot: " + s.slot);

            System.out.println("\n========== PATIENT REFERRAL ==========");

            // orElseGet provides the manual referral fallback.
            String result = summary.orElseGet(() ->
                "No suitable specialist found. Manual referral required.");

            System.out.println("Patient: " + patient.name);
            System.out.println(result);

        } catch (PatientNotFoundException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        sc.close();
    }
}