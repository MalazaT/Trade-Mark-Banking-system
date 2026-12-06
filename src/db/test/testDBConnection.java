package db.test;

import db.DBConnection;

public class testDBConnection {
    
    public static void main(String[] args) {
        try{
             DBConnection.getConnection();

            System.out.println("Database is Connected Successfully!");

        }catch( Exception exce){
            exce.printStackTrace();
        }
    }
}
