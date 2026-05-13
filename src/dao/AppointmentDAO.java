package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;



//package swasthyasetu.dao;

import java.sql.*;

public class AppointmentDAO {

    private Connection connection;

    public AppointmentDAO(Connection connection) {
        this.connection = connection;
    }

    // CHECK SLOT AVAILABILITY
    public boolean isDoctorAvailable(int doctorId, String date, String startTime, String endTime) {

        String query = "SELECT COUNT(*) FROM appointments " +
                "WHERE doctor_id=? AND appointment_date=? " +
                "AND (start_time < ? AND end_time > ?)";

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, doctorId);
            ps.setString(2, date);
            ps.setString(3, endTime);
            ps.setString(4, startTime);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) == 0; // 0 → free
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    // BOOK APPOINTMENT
//    public void book(int patientId, int doctorId, String date, String startTime, String endTime) {
//
//        String query = "INSERT INTO appointments(patient_id, doctor_id, appointment_date, start_time, end_time, status) VALUES (?, ?, ?, ?, ?, ?)";
//
//        try (PreparedStatement ps = connection.prepareStatement(query)) {
//
//            ps.setInt(1, patientId);
//            ps.setInt(2, doctorId);
//            ps.setString(3, date);
//            ps.setString(4, startTime);
//            ps.setString(5, endTime);
//            ps.setString(6, "Scheduled");
//
//            ps.executeUpdate();
//            System.out.println("Appointment Booked!");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//for bill update it

    public int book(int patientId, int doctorId, String date, String startTime, String endTime) {

        String query = "INSERT INTO appointments(patient_id, doctor_id, appointment_date, start_time, end_time, status) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setString(3, date);
            ps.setString(4, startTime);
            ps.setString(5, endTime);
            ps.setString(6, "Scheduled");

            ps.executeUpdate();

            // 🔥 get generated appointment ID
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int appointmentId = rs.getInt(1);
                System.out.println("Appointment Booked!");
                return appointmentId;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }
}