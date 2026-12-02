// Patient.java
// Stores the details of one patient.

public class Patient {
    private int id;
    private String name;
    private int age;
    private String symptoms;
    private int severity;   // 1 = most critical, 5 = least urgent

    public Patient(int id, String name, int age, String symptoms, int severity) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.symptoms = symptoms;
        this.severity = severity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public int getSeverity() {
        return severity;
    }

    public void setSeverity(int severity) {
        this.severity = severity;
    }

    // prints the table heading
    public static void printHeader() {
        System.out.printf("%-5s %-20s %-5s %-30s %-8s%n", "ID", "Name", "Age", "Symptoms", "Severity");
        System.out.println("-------------------------------------------------------------------------");
    }

    // prints one patient as a row in the table
    public void printRow() {
        System.out.printf("%-5d %-20s %-5d %-30s %-8d%n", id, name, age, symptoms, severity);
    }
}
