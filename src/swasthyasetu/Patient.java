package swasthyasetu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Queue;
import java.util.Scanner;

public class Patient {
    private Connection connection;//we have to import the sql.Connection interface
    private Scanner scanner;
    //constructor
    public Patient(Connection connection,Scanner scanner){
        this.connection=connection;
        this.scanner=scanner;
    }

    public void addPatient(){
        System.out.println("enter Patient Name: ");
        String name=scanner.next();
        System.out.println("enter Patient Age: ");
        int age=scanner.nextInt();
        System.out.println("enter Patient Gender: ");
        String gender=scanner.next();

        //try catch block isiliye le rhe h kyuki hm db ke sth connect kr rhe h or jb bhi hm db ke
        // sth connection interface ka use  krke connect  h to ek exception aata h sql exception.
        // .to isi exception ko hm catch krte h
        try{

//            connection ka use krke ek prepared statement  banana h

            String query="INSERT INTO patients(name,age,gender) VALUES(?,?,?)";//? means placeholders
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            //set preparedstatement ,hm yaha placeholders ki value set kr rhe h

            preparedStatement.setString(1,name);
            preparedStatement.setInt(2,age);
            preparedStatement.setString(3,gender);

            //ab  hmne ye check kiya ki is partucular query se kitne rows affect hue h
            int affectedRows=preparedStatement.executeUpdate();
            if(affectedRows>0){
                System.out.println("Patient added successfully!!");
            }else{
                //means db ke ander kuch change nhu hua to patient add kese hoga
                System.out.println("Failed to add Patient!!");
            }


        }catch(SQLException e ){
            e.printStackTrace();
        }
    }
    //view patient
    public void viewPatients(){
        //read operation perform krna h hme
        String query="select * from patients";
//        jb bhi hm log statements ka use krenge to sqlexception aayega
        try{
            //execute this particular query
            //vese to ye normal tarike se bhi ho jata lekin fr bhi hm preparedstaemetn ka use
            // krenge kyuki isse performance acha hota h as compare t normal

            PreparedStatement preparedStatement=connection.prepareStatement(query);
            //execute it
            ResultSet resultSet=preparedStatement.executeQuery();
            //result set ek interface h or jo bhi result ya data db se aata h basicaaly ek table aa
            // rhi hoti h  to usko hold krta h or fr uske uper ek next naam ke method se pointer set
            // krta h  or usko print krata jata h
//maan ke chalo patient me 4 field h to agr mene data direct print karaya to mera to pura console fill
// ho jaega to hm ese me pehle formate krenge fr print karaenge
        //we use formate specifier java ke ander
            System.out.println("Patients: ");//heading rahegi table ki
            System.out.println("+------------+--------------+--------+----------+");
            System.out.println("| Patients Id| Name         | Age    | Gender   |");
            System.out.println("+------------+--------------+--------+----------+");


            while(resultSet.next()){
                //sql table se data ko lekr aayenge or java me store krte jaenge
                int id =resultSet.getInt("id");//hm specific field se data ko extract
                // kr rhe h or iske ander sql ki field name likh denge
                String name =resultSet.getString("name");
                int age =resultSet.getInt("age");
                String gender =resultSet.getString("gender");

                System.out.printf("|%-12s|%-14s|%-8s|%-10s|\n",id,name,age ,gender);//printf formate krne me help krta h
                System.out.println();
                System.out.println("+------------+--------------+--------+----------+");

            }



        }catch(SQLException e){
            e.printStackTrace();

        }
    }
    //check patient
    public boolean getPatientById(int id)
    {
        String query="select * from patients where id=?";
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
