package repositories.memoires;

import models.Account;
import repositories.AccountRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class InMemoryAccountRepository implements AccountRepository {
    private Map<String, List<Account>> userAccounts = new HashMap<>();

    @Override
    public void newAccount(String email, Account account) {
        List<Account> accounts = userAccounts.computeIfAbsent(email, k -> new ArrayList<>());

        for (Account existingAccount : accounts) {
            if (existingAccount.getAccountType().equals(account.getAccountType())) {
                System.out.println("Account of type " + account.getAccountType() + " already exists for this user.");
                return;
            }
        }
        accounts.add(account);
        System.out.println("New account created with type: " + account.getAccountType());
    }


    public List<Account> getcAcountsByEmail(String email) {
        return userAccounts.getOrDefault(email, new ArrayList<>());
    }

    @Override
    public void save(Account account) {
        List<Account> accounts = userAccounts.get(account.getAccountType());

        if (accounts != null) {
            for (int i = 0; i < accounts.size(); i++) {
                if (accounts.get(i).getAccountType().equals(account.getAccountType())) {
                    accounts.set(i, account);
                    return;
                }
            }
        } else {
            userAccounts.put(account.getAccountType(), new ArrayList<>());
            userAccounts.get(account.getAccountType()).add(account);
        }
    }

    public Account getAccountByEmailAndType(String email, String accountType) {
        List<Account> accounts = userAccounts.get(email);

        if (accounts != null) {
            for (Account account : accounts) {
                if (account.getAccountType().equals(accountType)) {
                    return account;
                }
            }
        }
        return null;
    }
}
