package models;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String id;
    private String fullName;
    private String email;
    private String address;
    private String password;
    private List<Account> accounts;

    // Constructor
    public User(String id, String fullName, String email, String address, String password) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.address = address;
        this.password = password;
        this.accounts = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String FullName){
        this.fullName = FullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address){
        this.address = address;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String Password){
        this.address = Password;
    }
    public List<Account> getAccounts() {
        return accounts;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }
}
