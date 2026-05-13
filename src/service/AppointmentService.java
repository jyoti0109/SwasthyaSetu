package service;

//package swasthyasetu.service;
//package service;

//import swasthyasetu.dao.*;

import dao.AppointmentDAO;
import dao.BillDAO;
import dao.DoctorDAO;
import dao.PatientDAO;




public class AppointmentService {


    private BillDAO billDAO;

    private PatientDAO patientDAO;
    private DoctorDAO doctorDAO;
    private AppointmentDAO appointmentDAO;

    //    public AppointmentService(PatientDAO p, DoctorDAO d, AppointmentDAO a) {
//        this.patientDAO = p;
//        this.doctorDAO = d;
//        this.appointmentDAO = a;
//    }
    //add bill ke liye update krenge ise
    public AppointmentService(PatientDAO p, DoctorDAO d, AppointmentDAO a, BillDAO b) {
        this.patientDAO = p;
        this.doctorDAO = d;
        this.appointmentDAO = a;
        this.billDAO = b;
    }

    public AppointmentService(PatientDAO patientDAO, DoctorDAO doctorDAO, AppointmentDAO appointmentDAO) {
    }

//    public void bookAppointment(int patientId, int doctorId, String date, String startTime, String endTime) {
//
//        if (!patientDAO.exists(patientId) || !doctorDAO.exists(doctorId)) {
//            System.out.println("Invalid patient or doctor!");
//            return;
//        }
//
//        if (!appointmentDAO.isDoctorAvailable(doctorId, date, startTime, endTime)) {
//            System.out.println("Doctor not available in this slot!");
//            return;
//        }
//
//        appointmentDAO.book(patientId, doctorId, date, startTime, endTime);
//    }
//


    public void bookAppointment(int patientId, int doctorId, String date, String startTime, String endTime) {

        if (!patientDAO.exists(patientId) || !doctorDAO.exists(doctorId)) {
            System.out.println("Invalid patient or doctor!");
            return;
        }

        if (!appointmentDAO.isDoctorAvailable(doctorId, date, startTime, endTime)) {
            System.out.println("Doctor not available in this slot!");
            return;
        }

        int appointmentId = appointmentDAO.book(patientId, doctorId, date, startTime, endTime);

        // 🔥 BILL GENERATION
        if (appointmentId != -1) {
            double fee = doctorDAO.getDoctorFee(doctorId);
            billDAO.createBill(appointmentId, fee);
        }
    }
}