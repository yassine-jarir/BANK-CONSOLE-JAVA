package services;

import repositories.AccountRepository;
import repositories.UserRepository;
import models.Account;
import models.User;

import java.math.BigDecimal;
import java.util.List;

public class AccountService {
    private UserRepository userRepository;
    private AccountRepository accountRepository;

    public AccountService(UserRepository userRepository, AccountRepository accountRepository) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
    }

    public void createAccount(String email, String accountType, BigDecimal balance) {
        User user = userRepository.findByEmail(email);
        if (user != null) {
            Account newAccount = new Account(accountType, balance);
            accountRepository.newAccount(email, newAccount);
            System.out.println("Account created with type: " + accountType);
        } else {
            System.out.println("User not found.");
        }
    }

    public List<Account> getcAcountsByEmail(String email) {
        return accountRepository.getcAcountsByEmail(email);
    }

}
