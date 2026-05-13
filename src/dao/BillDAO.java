package dao;

import java.sql.*;

public class BillDAO {

    private Connection connection;

    public BillDAO(Connection connection) {
        this.connection = connection;
    }

    // 🔹 CREATE BILL
    public void createBill(int appointmentId, double amount) {

        String query = "INSERT INTO bills(appointment_id, amount, payment_status) VALUES (?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, appointmentId);
            ps.setDouble(2, amount);
            ps.setString(3, "Pending");

            ps.executeUpdate();

            System.out.println("Bill Generated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 VIEW BILLS (Formatted Table Output)
    public void viewBills() {

        String query = "SELECT * FROM bills";

        try (PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== BILLS =====");
            System.out.println("+----+---------------+--------------+----------+");
            System.out.println("| ID | AppointmentID | Amount       | Status   |");
            System.out.println("+----+---------------+--------------+----------+");

            while (rs.next()) {

                int id = rs.getInt("id");
                int appointmentId = rs.getInt("appointment_id");
                double amount = rs.getDouble("amount");
                String status = rs.getString("payment_status");

                System.out.printf("|%-4d|%-15d|%-14.2f|%-10s|\n",
                        id, appointmentId, amount, status);
            }

            System.out.println("+----+---------------+--------------+----------+");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // 🔹 MARK BILL AS PAID
    public void markAsPaid(int billId) {

        String query = "UPDATE bills SET payment_status = 'Paid' WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, billId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Bill marked as PAID ✅");
            } else {
                System.out.println("Invalid Bill ID ❌");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}