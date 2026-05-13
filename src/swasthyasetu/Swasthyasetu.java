package swasthyasetu;

import java.sql.*;
import java.util.Scanner;

public class Swasthyasetu {

//    private static final String url = "jdbc:mysql://localhost:3306/?user=root";
private static final String url = "jdbc:mysql://localhost:3306/hospital";///hme db ka naam likna h

    private static final String username = "root";
    private static final String password = "JyotiGautam2026!";

    public static void main(String[] args) {
        try{
            //ye line jitne bhi drivers db ko connect krne se liye imp h unko load kr dega //ye ek exception throw krta
//            h classnotfound
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            e.printStackTrace();
        }

        //
        Scanner scanner = new Scanner(System.in);
        //ab hm connection banaenge db ke sth
        try{
            //ye method (getconnection) jb bhi invoke hota h to ek exceptionaata h sqlexception
            Connection connection = DriverManager.getConnection(url, username, password);
            Patient patient = new Patient(connection, scanner);
            Doctor doctor = new Doctor(connection);
            //ye tb tk true rahega jb tk hm isse bahr nhi aa jate
            while(true){
                System.out.println("HOSPITAL MANAGEMENT SYSTEM ");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. View Doctors");
                System.out.println("4. Book Appointment");
                System.out.println("5. Exit");
                System.out.println("Enter your choice: ");
                int choice = scanner.nextInt();

                switch(choice){
                    case 1:
                        // Add Patient
                        patient.addPatient();
                        System.out.println();
                        break;
                    case 2:
                        // View Patient
                        patient.viewPatients();
                        System.out.println();
                        break;
                    case 3:
                        // View Doctors
                        doctor.viewDoctors();
                        System.out.println();
                        break;
                    case 4:
                        // Book Appointment
                        bookAppointment(patient, doctor, connection, scanner);
                        System.out.println();
                        break;
                    case 5:
                        System.out.println("THANK YOU! FOR USING SWASTHYASETU!!");
                        return;
                    default:
                        System.out.println("Enter valid choice!!!");
                        break;
                }

            }

        }catch (SQLException e){
            e.printStackTrace();
        }
    }

//connection ka instance isiliye liya taki hm db se interact krna chahte h
    public static void bookAppointment(Patient patient, Doctor doctor, Connection connection, Scanner scanner){
        //IST WE ADD Patient then we check doctor fr ye jis dr ki appointment lena chahta h vo available h ya nhi ye
        // check hoga fr uske baad appoint hoga

        System.out.print("Enter Patient Id: ");
        int patientId = scanner.nextInt();
        System.out.print("Enter Doctor Id: ");
        int doctorId = scanner.nextInt();

        System.out.print("Enter appointment date (YYYY-MM-DD): ");
        String appointmentDate = scanner.next();

        if(patient.getPatientById(patientId) && doctor.getDoctorById(doctorId)){

            if(checkDoctorAvailability(doctorId, appointmentDate, connection)){
                String appointmentQuery = "INSERT INTO appointments(patient_id, doctor_id, appointment_date) VALUES(?, ?, ?)";
                try {
                    PreparedStatement preparedStatement = connection.prepareStatement(appointmentQuery);
                    preparedStatement.setInt(1, patientId);
                    preparedStatement.setInt(2, doctorId);
                    preparedStatement.setString(3, appointmentDate);

                    int rowsAffected = preparedStatement.executeUpdate();

                    //means hamara db kuch change hua to kuch add hua hoga to affected row>0 hogi
                    if(rowsAffected>0){
                        System.out.println("Appointment Booked!");
                    }else{
                        System.out.println("Failed to Book Appointment!");
                    }
                }catch (SQLException e){
                    e.printStackTrace();
                }
            }else{
                System.out.println("Doctor not available on this date!!");
            }
        }else{
            System.out.println("Either doctor or patient doesn't exist!!!");
        }
    }

    public static boolean checkDoctorAvailability(int doctorId, String appointmentDate, Connection connection){
        String query = "SELECT COUNT(*) FROM appointments WHERE doctor_id = ? AND appointment_date = ?";
        //count(*) asterik means no. of rows bataega ki is paritcular query ke liye kitna rows aa rha h  means agr 1 ya
        // usse jyada aaya to dr already booked h  or agr 0 aaya to dr free h
        try{
            //ye value jo hm denge uske acc query bnegi
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, doctorId);
            preparedStatement.setString(2, appointmentDate);

            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()){
                int count = resultSet.getInt(1);
                if(count==0){
                    return true;
                }else{
                    return false;
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
