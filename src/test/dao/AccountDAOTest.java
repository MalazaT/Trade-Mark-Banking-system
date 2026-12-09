package test.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.math.BigDecimal;
import java.sql.SQLException;

import org.junit.Test;

import dao.AccountDAO;
import model.account;

public class AccountDAOTest {
    
    AccountDAO dao=new AccountDAO();


    //Test if account return corrent account number from Database
    @Test 
    public void testAccountNumberMethod()throws SQLException {
        account account=dao.getAccountByNumber(20260013);
        assertNotNull(account);
        assertEquals(20260013, account.getAccountNumber());
    }

    //Test if balance is returned from the database
    @Test
    public void testReturnBalanceMethod() throws SQLException{
        BigDecimal balance= dao.getBalance( 20260014);
        assertNotNull(balance);
        assertTrue(balance.compareTo(BigDecimal.ZERO)>=0);
    }

    //Test if balance can be updated
    @Test
    public void testBalanceUpdateMethod() throws SQLException{
        boolean updateResults= dao.updateBalance(20260014, new BigDecimal("520.55"));
        assertNotNull(updateResults);
        assertTrue(updateResults);
    } 

    //Test if an account can be blocked
    @Test 
    public void testBlockAccountMethod() throws SQLException{
        boolean blockAccount= dao.blockAccount(20260013);
        assertTrue(blockAccount);
    }

    //Test if an account can be activated
    @Test
    public void testActivateAccountMethod() throws SQLException{
        boolean activateAccount= dao.activateAccount(20260013);
        assertTrue(activateAccount);
    }

    //Test if an account exist in database
    @Test 
    public void testCheckAccountMethod() throws SQLException{
        account account= dao.getAccountByNumber(20260013);
        assertNotNull(account);
    }

    //Test if the system return an error if an account does not exist
    @Test 
    public void testInvalidAccountMethod() throws SQLException{
        account account= dao.getAccountByNumber(99999999);
        assertNull(account);
    }


    
}
