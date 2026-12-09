package test.dao;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import org.junit.Test;

import static org.junit.Assert.*;

import dao.TransactionDAO;
import model.transaction;

public class TransactionDAOTest {
    
    TransactionDAO dao= new TransactionDAO();

    //Test if transaction can return information
    @Test 
    public void testTransactionMethod() throws SQLException{
        transaction trans= new transaction(20260013,"DEPOSIT", new BigDecimal("200.50"),"JUnit Test Deposit");
        boolean result= dao.addTransaction(trans);
        assertTrue(result);
    }

    //Test if we can see transactions by an account
    @Test 
    public void testTransactionByAccountMethod() throws SQLException{
        List<transaction> trans= dao.getTransactionsByAccount(20260014);
        assertNotNull(trans);
    }

    //Test all if we can get all transactions
    @Test 
    public void testAllTransactionsMethod() throws SQLException{
        List<transaction> trans= dao.getAllTransactions();
        assertNotNull(trans);
        assertFalse(trans.isEmpty());
    }

    //Test if transaction contain accoun number
    @Test 
    public void testTransactionAccountMethod() throws SQLException{
        List<transaction> trans= dao.getTransactionsByAccount(20260014);

        if(!trans.isEmpty()){
            transaction transsi= trans.get(0);

        assertEquals(20260014,transsi.getAccountNumber());

        }
    }
}
