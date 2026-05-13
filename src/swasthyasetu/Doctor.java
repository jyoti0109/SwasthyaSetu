package swasthyasetu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Queue;
import java.util.Scanner;

public class Doctor {
    private Connection connection;//we have to import the sql.Connection interface
//    private Scanner scanner;//ye khi use hi nhi hua then remove it
    //constructor
    public Doctor(Connection connection){
        this.connection=connection;
//        this.scanner=scanner;
    }

//hm doctor roj roj add nhi krte direct administrator ke through add krte h

    //view patient
    public void viewDoctors(){
        //read operation perform krna h hme
        String query="select * from doctors";

        try{

            PreparedStatement preparedStatement=connection.prepareStatement(query);

            ResultSet resultSet=preparedStatement.executeQuery();

            System.out.println("Doctors: ");//heading rahegi table ki
            System.out.println("+------------+--------------+------------------+");
            System.out.println("| Doctors Id| Name          | Specialization   |");
            System.out.println("+------------+--------------+------------------+");


            while(resultSet.next()){

                int id =resultSet.getInt("id");
                String name =resultSet.getString("name");
                String specialization =resultSet.getString("specialization");

                System.out.printf("|%-12s|%-14s|%-18s|\n",id,name,specialization);
                System.out.println("+------------+--------------+------------------+");

            }

        }catch(SQLException e){
            e.printStackTrace();

        }
    }
    //check doctors
    public boolean getDoctorById(int id)
    {
        String query="select * from doctors where id=?";
        try{
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            preparedStatement.setInt(1,id);
            ResultSet resultSet=preparedStatement.executeQuery();

//            koi row aai h db se to data exist krta h nhi to false
            if(resultSet.next()){
                return true;
            }else{
                return  false;
            }


        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }

}
