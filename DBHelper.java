// DBHelper.java
// All the JDBC (MySQL) code is kept in this one class.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class DBHelper {
    private static final String URL = "jdbc:mysql://localhost:3306/triage_db";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";   // change this

    // opens a new connection to the database
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // inserts a new patient and returns the new ID (-1 if it failed)
    public int addPatient(String name, int age, String symptoms, int severity) {
        String sql = "INSERT INTO patients (name, age, symptoms, severity) VALUES (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, symptoms);
            ps.setInt(4, severity);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();   // the auto generated ID
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Error while adding patient: " + e.getMessage());
        }
        return -1;
    }

    // gets all patients whose status is WAITING (used when the program starts)
    public ArrayList<Patient> getWaitingPatients() {
        ArrayList<Patient> list = new ArrayList<>();
        String sql = "SELECT id, name, age, symptoms, severity FROM patients WHERE status = 'WAITING'";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Patient p = new Patient(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("symptoms"),
                        rs.getInt("severity"));
                list.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error while reading waiting patients: " + e.getMessage());
        }
        return list;
    }

    // gets all patients who are already treated
    public ArrayList<Patient> getTreatedPatients() {
        ArrayList<Patient> list = new ArrayList<>();
        String sql = "SELECT id, name, age, symptoms, severity FROM patients WHERE status = 'TREATED' ORDER BY id";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Patient p = new Patient(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("symptoms"),
                        rs.getInt("severity"));
                list.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error while reading treated patients: " + e.getMessage());
        }
        return list;
    }

    // marks a waiting patient as TREATED, returns true if it worked
    public boolean markTreated(int id) {
        String sql = "UPDATE patients SET status = 'TREATED' WHERE id = ? AND status = 'WAITING'";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Error while updating status: " + e.getMessage());
        }
        return false;
    }

    // changes severity of a waiting patient, returns true if it worked
    public boolean updateSeverity(int id, int severity) {
        String sql = "UPDATE patients SET severity = ? WHERE id = ? AND status = 'WAITING'";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, severity);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Error while updating severity: " + e.getMessage());
        }
        return false;
    }
}
