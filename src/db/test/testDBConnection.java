package db.test;
import db.DBConnection;

import java.sql.*;


public class testDBConnection {
    
    public static void main(String[] args) {
        try{
            Connection con= DBConnection.getConnection();

            System.out.println("Database is Connected Successfully!");

        }catch( Exception exce){
            exce.printStackTrace();
        }
    }
}
