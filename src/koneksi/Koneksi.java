package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Koneksi {


    private static Connection conn;


    public static Connection getConnection(){

        if(conn == null){

            try {

    Class.forName("com.mysql.cj.jdbc.Driver");

    String url = "jdbc:mysql://localhost:3306/simposko";
    String user = "root";
    String password = "";


    conn = DriverManager.getConnection(
            url,
            user,
            password
    );


    System.out.println("Database Terhubung");


}
catch(Exception e){

    System.out.println("Database Gagal : " + e.getMessage());

}

        }


        return conn;

    }

}