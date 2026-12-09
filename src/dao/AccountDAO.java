package dao;

import model.account;
import db.DBConnection;
import java.math.BigDecimal;
import java.sql.*;



public class AccountDAO {
    
    //Create Account
    public boolean createAccount(account Account) throws SQLException{
       
        String sql= """
                INSERT INTO Acoounts(user_id, balance, status) Values(?,?,?)
                    """;
        try(Connection con=DBConnection.getConnection();
        PreparedStatement ps= con.prepareStatement(sql)){

            ps.setInt(1, Account.getUserId());
            ps.setBigDecimal(2, Account.getBalance());
            ps.setString(3, Account.getStatus());
        
        return ps.executeUpdate()>0;

         }
    }

    //Find Account by Number
    public account getAccountByNumber(int accountNumber) throws SQLException{

        String sql="""
                SELECT * FROM Accounts WHERE account_number=?
                  """;
    
        try(Connection con= DBConnection.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1, accountNumber);

            ResultSet rs= ps.executeQuery();

            if(rs.next()){
                return new account(
                    rs.getInt("account_number"),
                    rs.getInt("user_id"),
                    rs.getBigDecimal("balance"),
                    rs.getString("status")
                );
            }
        }
    return null;
    }

    //get Balanace
    public BigDecimal getBalance (int accountNumber) throws SQLException{
         
        String sql="""
                SELECT balance FROM Accounts WHERE account_number=?
                  """;
        try (Connection con=DBConnection.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1, accountNumber);
            ResultSet rs=ps.executeQuery();

            if(rs.next()){
                return rs.getBigDecimal("balance");
            }
        }
    return BigDecimal.ZERO;
    }

    //update Balance
    public boolean updateBalance(int accountNumber,BigDecimal newBalance) throws SQLException{

        String sql="""
                UPDATE Accounts SET balance=? WHERE account_number=?
                """;
        try(Connection con=DBConnection.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){

            ps.setBigDecimal(1,newBalance);
            ps.setInt(2,accountNumber);

        return ps.executeUpdate() >0;
        }
    }

    //bLock Account
    public boolean blockAccount(int accountNumber) throws SQLException{

        String sql="""
                UPDATE Accounts SET status='BLOCKED' WHERE account_number=?
                  """;
        try(Connection con=DBConnection.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,accountNumber);
            return ps.executeUpdate() >0;
        }
    }

    //activate Account
    public boolean activateAccount(int accountNumber) throws SQLException{

        String sql="""
                UPDATE Accounts Set status= 'ACTIVE' WHERE account_number=?
                """;
        try(Connection con= DBConnection.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1, accountNumber);
            return ps.executeUpdate() >0;
        }
        
    }
}
