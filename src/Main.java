
import dao.*;
import service.AppointmentService;
import util.DBConnection;

import java.sql.Connection;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try {
            Connection conn = DBConnection.getConnection();

            PatientDAO patientDAO = new PatientDAO(conn);
            DoctorDAO doctorDAO = new DoctorDAO(conn);
            AppointmentDAO appointmentDAO = new AppointmentDAO(conn);
            BillDAO billDAO = new BillDAO(conn);

            AppointmentService service =
                    new AppointmentService(patientDAO, doctorDAO, appointmentDAO, billDAO);

            Scanner sc = new Scanner(System.in);

            while (true) {

                System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. View Doctors");
                System.out.println("4. Book Appointment");
                System.out.println("5. View Bills");
                System.out.println("6. Pay Bill");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");

                int ch = sc.nextInt();

                switch (ch) {

                    case 1:
                        System.out.print("Name: ");
                        String name = sc.next();

                        System.out.print("Age: ");
                        int age = sc.nextInt();

                        System.out.print("Gender: ");
                        String gender = sc.next();

                        patientDAO.addPatient(name, age, gender);
                        break;

                    case 2:
                        patientDAO.viewPatients();
                        break;

                    case 3:
                        doctorDAO.viewDoctors();
                        break;

                    case 4:
                        System.out.print("Patient ID: ");
                        int pid = sc.nextInt();

                        System.out.print("Doctor ID: ");
                        int did = sc.nextInt();

                        System.out.print("Date (YYYY-MM-DD): ");
                        String date = sc.next();

                        System.out.print("Start Time (HH:MM:SS): ");
                        String start = sc.next();

                        System.out.print("End Time (HH:MM:SS): ");
                        String end = sc.next();

                        service.bookAppointment(pid, did, date, start, end);
                        break;

                    case 5:
                        billDAO.viewBills();
                        break;

                    case 6:
                        System.out.print("Enter Bill ID to pay: ");
                        int billId = sc.nextInt();
                        billDAO.markAsPaid(billId);
                        break;

                    case 7:
                        System.out.println("Thank you!");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}