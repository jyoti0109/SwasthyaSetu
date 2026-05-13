package dao;

//package swasthyasetu.dao;

import java.sql.*;
//import Hospital_Management_System.model.Patient;

public class PatientDAO {

    private Connection connection;

    public PatientDAO(Connection connection) {
        this.connection = connection;
    }

    // ADD PATIENT
    public void addPatient(String name, int age, String gender) {

        if(age <= 0){
            System.out.println("Invalid age!");
            return;
        }

        String query = "INSERT INTO patients(name, age, gender) VALUES (?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);

            ps.executeUpdate();
            System.out.println("Patient added successfully!");

        } catch (SQLException e) {
            System.out.println("Error adding patient!");
        }
    }

    // CHECK PATIENT
    public boolean exists(int id) {
        String query = "SELECT * FROM patients WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            return false;
        }
    }

    // 🔹 VIEW ALL PATIENTS
    public void viewPatients() {

        String query = "SELECT * FROM patients";

        try (PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("Patients List:");
            System.out.println("+----+--------------+------+--------+");
            System.out.println("| ID | Name         | Age  | Gender |");
            System.out.println("+----+--------------+------+--------+");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String gender = rs.getString("gender");

                System.out.printf("|%-4d|%-14s|%-6d|%-8s|\n",
                        id, name, age, gender);
            }

            System.out.println("+----+--------------+------+--------+");

        } catch (SQLException e) {
            System.out.println("Error fetching patients!");
        }
    }
}