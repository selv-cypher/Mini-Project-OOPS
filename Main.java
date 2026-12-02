// Main.java
// Emergency Triage Management System
// Console menu that connects the heap and the MySQL database.

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static PatientHeap heap = new PatientHeap();
    static DBHelper db = new DBHelper();

    public static void main(String[] args) {
        // when the program starts, load all waiting patients from the database into the heap
        ArrayList<Patient> waiting = db.getWaitingPatients();
        for (Patient p : waiting) {
            heap.insert(p);
        }
        System.out.println(waiting.size() + " waiting patient(s) loaded from database.");

        int choice;
        do {
            showMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    treatNext();
                    break;
                case 3:
                    heap.display();
                    break;
                case 4:
                    changeSeverity();
                    break;
                case 5:
                    showTreated();
                    break;
                case 6:
                    System.out.println("Exiting. Stay safe!");
                    break;
                default:
                    System.out.println("Invalid choice. Enter 1 to 6.");
            }
        } while (choice != 6);
    }

    static void showMenu() {
        System.out.println();
        System.out.println("===== EMERGENCY TRIAGE SYSTEM =====");
        System.out.println("1. Add patient");
        System.out.println("2. Treat next patient");
        System.out.println("3. Show waiting list");
        System.out.println("4. Change severity");
        System.out.println("5. Show treated patients");
        System.out.println("6. Exit");
    }

    // keeps asking until the user types a valid number
    static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    static void addPatient() {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        int age = readInt("Age: ");
        System.out.print("Symptoms: ");
        String symptoms = sc.nextLine().trim();
        int severity = readInt("Severity (1 = critical ... 5 = non-urgent): ");

        if (name.isEmpty() || age <= 0 || severity < 1 || severity > 5) {
            System.out.println("Invalid input. Patient not added.");
            return;
        }

        // save in database first, then add to the heap
        int id = db.addPatient(name, age, symptoms, severity);
        if (id == -1) {
            System.out.println("Could not save patient to database.");
            return;
        }

        heap.insert(new Patient(id, name, age, symptoms, severity));
        System.out.println("Patient added with ID " + id);
    }

    static void treatNext() {
        Patient next = heap.peek();
        if (next == null) {
            System.out.println("No patients waiting.");
            return;
        }

        // update the database first, remove from heap only if it worked
        if (db.markTreated(next.getId())) {
            heap.extractMin();
            System.out.println("Treating: " + next.getName()
                    + " (ID " + next.getId() + ", severity " + next.getSeverity() + ")");
        } else {
            System.out.println("Database error. Try again.");
        }
    }

    static void changeSeverity() {
        int id = readInt("Patient ID: ");
        int newSeverity = readInt("New severity (1-5): ");

        if (newSeverity < 1 || newSeverity > 5) {
            System.out.println("Severity must be between 1 and 5.");
            return;
        }

        if (db.updateSeverity(id, newSeverity)) {
            heap.updateSeverity(id, newSeverity);
            System.out.println("Severity updated.");
        } else {
            System.out.println("No waiting patient found with that ID.");
        }
    }

    static void showTreated() {
        ArrayList<Patient> treated = db.getTreatedPatients();
        if (treated.isEmpty()) {
            System.out.println("No treated patients yet.");
            return;
        }

        Patient.printHeader();
        for (Patient p : treated) {
            p.printRow();
        }
    }
}
