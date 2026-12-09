package test.service;

import org.junit.*;
import java.math.*;
import java.sql.SQLException;
import service.BankingService;
import static org.junit.jupiter.api.Assertions.*;

public class junitBankingServiceTest {
    
    BankingService service= new BankingService();

    //Test should return True (able to Deposit)
    @Test 
    public void testDepositMethod() throws SQLException{
        boolean depositResult= service.deposit(20260013, new BigDecimal("1000.20"));
        assertTrue(depositResult);
    }

    //Test should return false (Negative amount/ Deposit amount entered is lower than 0)
    @Test 
    public void testNegativeDepositMethod() throws SQLException{
        boolean negativeDepositResult= service.deposit(20260014, new BigDecimal("-250.00"));
        assertFalse(negativeDepositResult);
    }

    //Test should return true (able to withdraw)
    @Test 
    public void testWithdrawMethod() throws SQLException{
        boolean withdrawResult= service.withdraw(20260014, new BigDecimal("900.50"));
        assertTrue(withdrawResult);
    }

    //Test should return false (Insufficient amount/ withdrawal amount is bigger than current available balance)
    @Test 
    public void testNegativeWithdrawMethod() throws SQLException{
        boolean negativeWithdrawResult= service.withdraw(20260013, new BigDecimal("900000.00"));
        assertFalse(negativeWithdrawResult);
    }

    //Test should return true (able to tranfer)
    @Test 
    public void testTranferMethod() throws SQLException{
        boolean transferResult= service.transferMoney(20260013, 20260014, new BigDecimal("120.50"));
        assertTrue(transferResult);
    }

    //Test should return true (able to check balance)
    @Test 
    public void testCheckBalanceMethod() throws SQLException{
        BigDecimal balanceResult= service.checkBalance(20260014);
        assertNotNull(balanceResult);

    }

}
