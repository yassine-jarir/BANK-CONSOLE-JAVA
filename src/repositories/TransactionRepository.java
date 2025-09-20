package repositories;

import models.Account;
import models.Transaction;
import models.User;

import java.util.List;

public interface TransactionRepository {
    void save(Transaction transaction);
    List<Transaction> getTransactionsByAccountId(String accountId);
}
