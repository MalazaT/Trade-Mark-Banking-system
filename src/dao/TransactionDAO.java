package dao;

import db.DBConnection;
import model.transaction;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    public boolean addTransaction(transaction transaction)
            throws SQLException {

        String sql =
                "INSERT INTO Transactions " +
                "(account_number, transaction_type, amount, description) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, transaction.getAccountNumber());
            ps.setString(2, transaction.getTransactionType());
            ps.setBigDecimal(3, transaction.getAmount());
            ps.setString(4, transaction.getDescription());

            return ps.executeUpdate() > 0;
        }
    }

    public List<transaction> getTransactionsByAccount(
            int accountNumber)
            throws SQLException {

        List<transaction> transactions =
                new ArrayList<>();

        String sql =
                "SELECT * FROM Transactions " +
                "WHERE account_number=? " +
                "ORDER BY transaction_date DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountNumber);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                transaction transaction =
                        new transaction(
                                rs.getInt("transaction_id"),
                                rs.getInt("account_number"),
                                rs.getString("transaction_type"),
                                rs.getBigDecimal("amount"),
                                rs.getString("description"),
                                rs.getTimestamp("transaction_date")
                        );

                transactions.add(transaction);
            }
        }

        return transactions;
    }

    public List<transaction> getAllTransactions()
            throws SQLException {

        List<transaction> transactions =
                new ArrayList<>();

        String sql =
                "SELECT * FROM Transactions " +
                "ORDER BY transaction_date DESC";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                transaction transaction =
                        new transaction(
                                rs.getInt("transaction_id"),
                                rs.getInt("account_number"),
                                rs.getString("transaction_type"),
                                rs.getBigDecimal("amount"),
                                rs.getString("description"),
                                rs.getTimestamp("transaction_date")
                        );

                transactions.add(transaction);
            }
        }

        return transactions;
    }
}