package repositories.memoires;

import models.Account;
import models.Transaction;
import models.User;
import repositories.TransactionRepository;

import java.util.ArrayList;
import java.util.List;

public class InMemoryTransactionRepository implements TransactionRepository {
    private List<Transaction> transactions = new ArrayList<>();

    @Override
    public void save(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> getTransactionsByAccountId(String accountId) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction transaction : transactions) {
            if (transaction.getAccountId().equals(accountId)) {
                result.add(transaction);
            }
        }
        return result;
    }





}

