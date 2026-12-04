package service;

import dao.AccountDAO;
import dao.TransactionDAO;
import model.account;
import model.transaction;

import java.math.BigDecimal;
import java.sql.SQLException;

public class BankingService {

    private final AccountDAO accountDAO;
    private final TransactionDAO transactionDAO;

    public BankingService() {
        accountDAO = new AccountDAO();
        transactionDAO = new TransactionDAO();
    }


    // Deposit
    public boolean deposit(
            int accountNumber,
            BigDecimal amount)
            throws SQLException {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        account account =
                accountDAO.getAccountByNumber(accountNumber);

        if (account == null) {
            return false;
        }

        if (account.getStatus().equals("BLOCKED")) {
            return false;
        }

        BigDecimal currentBalance =
                accountDAO.getBalance(accountNumber);

        BigDecimal newBalance =
                currentBalance.add(amount);

        accountDAO.updateBalance(
                accountNumber,
                newBalance);

        transactionDAO.addTransaction(
                new transaction(
                        accountNumber,
                        "DEPOSIT",
                        amount,
                        "Cash Deposit"
                )
        );
        return true;
    }


    // Withdraw
    public boolean withdraw(
            int accountNumber,
            BigDecimal amount)
            throws SQLException {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        account account =
                accountDAO.getAccountByNumber(accountNumber);

        if (account == null) {
            return false;
        }

        if (account.getStatus().equals("BLOCKED")) {
            return false;
        }

        BigDecimal currentBalance =
                accountDAO.getBalance(accountNumber);

        if (amount.compareTo(currentBalance) > 0) {
            return false;
        }

        BigDecimal newBalance =
                currentBalance.subtract(amount);

        accountDAO.updateBalance(
                accountNumber,
                newBalance);

        transactionDAO.addTransaction(
                new transaction(
                        accountNumber,
                        "WITHDRAW",
                        amount,
                        "Cash Withdrawal"
                )
        );
        return true;
    }


    // Transfer
    public boolean transferMoney(
            int senderAccount,
            int receiverAccount,
            BigDecimal amount)
            throws SQLException {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        account sender =
                accountDAO.getAccountByNumber(senderAccount);

        account receiver =
                accountDAO.getAccountByNumber(receiverAccount);

        if (sender == null || receiver == null) {
            return false;
        }

        if (sender.getStatus().equals("BLOCKED")) {
            return false;
        }

        if (receiver.getStatus().equals("BLOCKED")) {
            return false;
        }

        BigDecimal senderBalance =
                sender.getBalance();

        if (amount.compareTo(senderBalance) > 0) {
            return false;
        }

        accountDAO.updateBalance(
                senderAccount,
                senderBalance.subtract(amount));

        accountDAO.updateBalance(
                receiverAccount,
                receiver.getBalance().add(amount));

        transactionDAO.addTransaction(
                new transaction(
                        senderAccount,
                        "TRANSFER_OUT",
                        amount,
                        "Transfer to Account "
                                + receiverAccount
                )
        );

        transactionDAO.addTransaction(
                new transaction(
                        receiverAccount,
                        "TRANSFER_IN",
                        amount,
                        "Transfer from Account "
                                + senderAccount
                )
        );
        return true;
    }



    
    // Check Balance
    public BigDecimal checkBalance(
            int accountNumber)
            throws SQLException {

        return accountDAO.getBalance(accountNumber);
    }
}