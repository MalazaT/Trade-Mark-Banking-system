package test.service;

import service.*;
import java.math.*;

public class manualBankingServiceTest {

    public static void main(String[] args){
        try{
            BankingService service= new BankingService();

            System.out.println("\n**********TRADEMARK BANKING SERVICE TESTS**********");

            //Deposit Test
            boolean depositResult= service.deposit(20260013, new BigDecimal("250.50"));
            System.out.println("Deposit Test: "+depositResult);


            //Withdraw Test
            boolean withdrawResult= service.withdraw(20260013,new BigDecimal("780.00"));
            System.out.println("Withdraw Test: "+ withdrawResult);


            //Transfer Test
            boolean transferResult= service.transferMoney(20260013, 20260014, new BigDecimal("150.50"));
            System.out.println("Tranfer Test: "+transferResult);


            //Check Current Balance
            BigDecimal checkBalance= service.checkBalance(20260013);
            System.out.println("Current Balance: "+checkBalance);


            System.out.println("**********TESTS COMPLETED**********");

        }catch(Exception exce){
            System.out.println("Test Failed: "+ exce.getMessage());
            exce.printStackTrace();
        }

    }
}
