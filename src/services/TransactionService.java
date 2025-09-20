package services;

import models.Account;
import models.Transaction;
import repositories.AccountRepository;
import repositories.TransactionRepository;
import java.math.BigDecimal;
import java.util.List;

public class TransactionService {
    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;

    public TransactionService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public void deposit(String email, String accountType, BigDecimal amount) {
        List<Account> userAccounts = accountRepository.getcAcountsByEmail(email);

        for (Account account : userAccounts) {
            if (account.getAccountType().equals(accountType)) {
                BigDecimal newBalance = account.getSolde().add(amount);
                account.setSolde(newBalance);
                System.out.println("Deposited " + amount + " to " + accountType + " account. New balance: " + newBalance);
                return;
            }
        }
        System.out.println("Account type " + accountType + " not found for this user.");
    }

    public BigDecimal draw(String email, String accountTypeDraw, BigDecimal drawAmount) {
        List<Account> userAccounts = accountRepository.getcAcountsByEmail(email);

        for (Account account : userAccounts) {
            if (account.getAccountType().equals(accountTypeDraw)) {
                if (drawAmount.compareTo(BigDecimal.ZERO) <= 0) {
                    System.out.println("Amount must be greater than zero.");
                    return BigDecimal.ZERO;
                }

                if (account.getSolde().compareTo(drawAmount) >= 0) {
                    BigDecimal newSolde = account.getSolde().subtract(drawAmount);
                    account.setSolde(newSolde);

                    System.out.println("Withdrawn " + drawAmount + " from " + accountTypeDraw + " account. New balance: " + newSolde);
                } else {
                    System.out.println("Insufficient balance.");
                }
                return drawAmount;
            }
        }
        System.out.println("Account type not found.");
        return BigDecimal.ZERO;
    }


    public void transfer(String senderEmail, String senderAccountType, String receiverEmail, String receiverAccountType, BigDecimal amount) {
        Account senderAccount = accountRepository.getAccountByEmailAndType(senderEmail, senderAccountType);
        Account receiverAccount = accountRepository.getAccountByEmailAndType(receiverEmail, receiverAccountType);

        if (senderAccount != null && receiverAccount != null) {
            if (senderAccount.getSolde().compareTo(amount) >= 0) {
                senderAccount.setSolde(senderAccount.getSolde().subtract(amount));
                receiverAccount.setSolde(receiverAccount.getSolde().add(amount));

                accountRepository.save(senderAccount);
                accountRepository.save(receiverAccount);

                Transaction transferOut = new Transaction(senderAccount.getRib(), "TRANSFEROUT", amount, receiverAccount.getRib(), "Transferred to " + receiverAccount.getRib());
                Transaction transferIn = new Transaction(receiverAccount.getRib(), "TRANSFERIN", amount, senderAccount.getRib(), "Transferred from " + senderAccount.getRib());

                transactionRepository.save(transferOut);
                transactionRepository.save(transferIn);

                System.out.println("Transfer successful! " + amount + " transferred from " + senderAccount.getRib() + " to " + receiverAccount.getRib());
            } else {
                System.out.println("Insufficient balance.");
            }
        } else {
            System.out.println("One or both accounts not found.");
        }
    }

}
