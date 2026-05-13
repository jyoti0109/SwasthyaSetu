package dao;

//package swasthyasetu.dao;

import java.sql.*;

public class DoctorDAO {

    private Connection connection;

    // constructor -> connection inject kr rhe h
    public DoctorDAO(Connection connection) {
        this.connection = connection;
    }

    // 🔹 VIEW ALL DOCTORS
    public void viewDoctors() {

        String query = "SELECT * FROM doctors";

        try (PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("Doctors List:");
            System.out.println("+----+--------------+------------------+--------+");
            System.out.println("| ID | Name         | Specialization   | Fee    |");
            System.out.println("+----+--------------+------------------+--------+");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String specialization = rs.getString("specialization");
                double fee = rs.getDouble("fee");

                System.out.printf("|%-4d|%-14s|%-18s|%-8.2f|\n",
                        id, name, specialization, fee);
            }

            System.out.println("+----+--------------+------------------+--------+");

        } catch (SQLException e) {
            System.out.println("Error fetching doctors!");
        }
    }

    // 🔹 CHECK DOCTOR EXISTENCE
    public boolean exists(int id) {

        String query = "SELECT id FROM doctors WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            return rs.next(); // agar row mili to true

        } catch (SQLException e) {
            return false;
        }
    }

    // 🔹 GET DOCTOR FEE (Billing ke liye useful)
    public double getDoctorFee(int doctorId) {

        String query = "SELECT fee FROM doctors WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, doctorId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("fee");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
}