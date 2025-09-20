package repositories;

import models.Account;
import models.User;

import java.util.List;

public interface AccountRepository {
    void newAccount(String email, Account account);
    List<Account> getcAcountsByEmail(String email);
    void save(Account account);
    Account getAccountByEmailAndType(String senderEmail, String senderAccountType);
}

