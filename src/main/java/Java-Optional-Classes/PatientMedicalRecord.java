import java.util.*;

public class PatientMedicalRecord {

    /*
     * Retrieves patient information and the latest medical diagnosis.
     * Optional chaining distinguishes a missing patient from a missing
     * medical record or diagnosis.
     */

    static class PatientNotFoundException extends RuntimeException {
        PatientNotFoundException(String message) {
            super(message);
        }
    }

    static class MedicalRecord {
        String diagnosis, doctor;

        MedicalRecord(String diagnosis, String doctor) {
            this.diagnosis = diagnosis;
            this.doctor = doctor;
        }
    }

    static class Patient {
        String id, name;
        int age;
        Optional<MedicalRecord> record;

        Patient(String id, String name, int age, MedicalRecord record) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.record = Optional.ofNullable(record);
        }
    }

    static class PatientRepository {
        List<Patient> patients;

        PatientRepository(List<Patient> patients) {
            this.patients = patients;
        }

        Optional<Patient> findByPatientId(String id) {
            return patients.stream()
                .filter(p -> p.id.equals(id))
                .findFirst();
        }
    }

    static Patient requirePatient(PatientRepository repo, String id) {
        return repo.findByPatientId(id)
            .orElseThrow(() ->
                new PatientNotFoundException("Patient not found: " + id));
    }

    public static void main(String[] args) {

        List<Patient> patients = Arrays.asList(
            new Patient("P101", "Rahul", 25,
                new MedicalRecord("Diabetes", "Dr. Kumar")),
            new Patient("P102", "Sneha", 16,
                new MedicalRecord("Fever", "Dr. Ravi")),
            new Patient("P103", "Arjun", 45, null),
            new Patient("P104", "Kiran", 32,
                new MedicalRecord("Hypertension", "Dr. Meera"))
        );

        PatientRepository repo = new PatientRepository(patients);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient ID: ");
        String id = sc.nextLine();

        if (id.trim().isEmpty()) {
            System.out.println("Patient ID cannot be empty.");
            sc.close();
            return;
        }

        try {
            Patient patient = requirePatient(repo, id);

            System.out.println("\nPatient ID: " + patient.id);
            System.out.println("Name: " + patient.name);

            // filter() keeps only patients above 18.
            Optional<Patient> adult = Optional.of(patient)
                .filter(p -> p.age > 18);

            if (!adult.isPresent()) {
                System.out.println("Status: FILTERED");
                System.out.println("Reason: Patient is below 18 years.");
            } else {
                // map() retrieves the record and then its diagnosis.
                String diagnosis = adult
                    .map(p -> p.record)
                    .flatMap(record -> record)
                    .map(record -> record.diagnosis)
                    .orElse("Diagnosis not available");

                System.out.println("Diagnosis: " + diagnosis);
                System.out.println("Status: PATIENT FOUND");
            }

        } catch (PatientNotFoundException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        sc.close();
    }
}