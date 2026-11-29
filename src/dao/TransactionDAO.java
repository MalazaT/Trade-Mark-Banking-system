package dao;

import java.sql.*;
import java.util.*;
import db.DBConnection;
import model.transaction;

public class TransactionDAO {
    
    //add transaction
    public boolean addTransaction(transaction Transaction) throws SQLException{

        String sql="""
                INSERT INTO Transaction(account_number, transaction_type, amount, description) VALUES(?,?,?,?)
                    """;
    
        try(Connection con=DBConnection.getConnection();
        PreparedStatement ps= con.prepareStatement(sql)){

            ps.setInt(1, Transaction.getAccountNumber());
            ps.setString(2, Transaction.getTransactionType());
            ps.setBigDecimal(3, Transaction.getAmount());
            ps.setString(4, Transaction.getDescription());

            return ps.executeUpdate() > 0;
        }    
  }

  //get All Transaction for an Account
  public List<transaction> getTransactionsByAccount(int accountNumber) throws SQLException{

    List<transaction> transactions=new ArrayList<>();

    String sql="""
            SELECT * FROM Transaction WHERE account_number=? ORDER BY transaction_date DESC
                """;
    try(Connection con= DBConnection.getConnection();
    PreparedStatement ps= con.prepareStatement(sql)){

        ps.setInt(1, accountNumber);
        ResultSet rs = ps.executeQuery();

      while(rs.next()) {

            transaction transaction = new transaction();
            rs.getInt("transaction_id");
            rs.getInt("account_number");
            rs.getString("transaction_type");
            rs.getBigDecimal("amount");
            rs.getString("description");
            rs.getTimestamp("transaction_date");

                transactions.add(transaction);
            }
        }

    return transactions;
    }

    //get All Transactions
    public List<transaction> getAllTransactions() throws SQLException{

        List<transaction> Transactions= new ArrayList<>();

        String sql="""
                SELECT * FROM Transaction ORDER BY transaction_date DESC
                """;
        try (Connection con=DBConnection.getConnection();
        PreparedStatement ps= con.prepareStatement(sql)){

            ResultSet rs= ps.executeQuery();

            while(rs.next()) {

            transaction transaction = new transaction();
            rs.getInt("transaction_id");
            rs.getInt("account_number");
            rs.getString("transaction_type");
            rs.getBigDecimal("amount");
            rs.getString("description");
            rs.getTimestamp("transaction_date");

            Transactions.add(transaction);
            }
        }
    return Transactions;
    }
}

