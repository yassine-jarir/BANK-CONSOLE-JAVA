import repositories.AccountRepository;
import repositories.TransactionRepository;
import repositories.memoires.InMemoryTransactionRepository;
import services.AccountService;
import repositories.UserRepository;
import repositories.memoires.InMemoryAccountRepository;
import repositories.memoires.InMemoryUserRepository;
import models.User;
import models.Account;
import services.AuthService;
import services.TransactionService;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserRepository userRepository = new InMemoryUserRepository();
        AccountRepository accountRepository = new InMemoryAccountRepository();
        AuthService authService = new AuthService(userRepository);
        AccountService accountService = new AccountService(userRepository, accountRepository);
        Scanner scanner = new Scanner(System.in);
        TransactionRepository transactionRepository = new InMemoryTransactionRepository();
        TransactionService transactionService = new TransactionService(accountRepository, transactionRepository );
        boolean loggedIn = false;
        User loggedInUser = null;

        while (true) {
            if (loggedIn) {
                System.out.println("###########################################################");

                System.out.println("\nWelcome, " + loggedInUser.getEmail());
                System.out.println("1. Create Account");
                System.out.println("2. List My Accounts");
                System.out.println("3. Deposit");
                System.out.println("4. Withdraw");
                System.out.println("5. Transfer");
                System.out.println("6. Transaction history");
                System.out.println("7. Update profile");
                System.out.println("8. Change password");
                System.out.println("9. Close account");
                System.out.println("10. Logout");
                System.out.println("11. Exit");

                System.out.print("Enter choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.println("Enter the type of the account : savings - salary ");
                        String accountType = scanner.nextLine();
                        // System.out.println("Enter the initial balance: ");
                        BigDecimal balance = BigDecimal.valueOf(0);

                        accountService.createAccount(loggedInUser.getEmail(), accountType, balance);
                        break;

                    case 2:
                         System.out.println("Listing Accounts...");

                        if (loggedInUser != null) {
                             List<Account> userAccounts = accountService.getcAcountsByEmail(loggedInUser.getEmail());

                             if (userAccounts.isEmpty()) {
                                System.out.println("No accounts found for this user.");
                            } else {
                                 for (Account account : userAccounts) {
                                    System.out.println("Account Type: " + account.getAccountType());
                                    System.out.println("RIB: " + account.getRib());
                                    System.out.println("Balance: " + account.getSolde());
                                    System.out.println("Status: " + (account.isActif() ? "Active" : "Inactive"));
                                    System.out.println("--------");
                                }
                            }
                        } else {
                            System.out.println("No user logged in.");
                        }
                        break;
                    case 3:
                        System.out.println("Select the account type to deposit into ( savings - salary ) ");
                        String accountTypeDepo = scanner.nextLine();

                        System.out.println("Enter the deposit amount: ");
                        BigDecimal depositAmount = BigDecimal.valueOf(scanner.nextDouble());
                        scanner.nextLine();

                        if (loggedInUser != null) {
                            transactionService.deposit(loggedInUser.getEmail(), accountTypeDepo, depositAmount);
                        } else {
                            System.out.println("Please log in first.");
                        }
                        break;
                    case 4:
                        System.out.println("Select the account type to draw into (e.g., Checking, Savings): ");
                        String accountTypeDraw = scanner.nextLine();

                        System.out.println("Enter the draw amount: ");
                        BigDecimal drawAmount = BigDecimal.valueOf(scanner.nextDouble());
                        scanner.nextLine();

                        if (loggedInUser != null) {
                            transactionService.draw(loggedInUser.getEmail(), accountTypeDraw, drawAmount);
                        } else {
                            System.out.println("Please log in first.");
                        }
                        break;
                    case 5:
                        System.out.println("Enter sender email: ");
                        String senderEmail = scanner.nextLine();
                        System.out.println("Enter sender account type (e.g., Checking, Savings): ");
                        String senderAccountType = scanner.nextLine();
                        System.out.println("Enter receiver email: ");
                        String receiverEmail = scanner.nextLine();
                        System.out.println("Enter receiver account type (e.g., Checking, Savings): ");
                        String receiverAccountType = scanner.nextLine();
                        System.out.println("Enter amount to transfer: ");
                        BigDecimal amount = scanner.nextBigDecimal();
                        transactionService.transfer(senderEmail, senderAccountType, receiverEmail, receiverAccountType, amount);
                        break;

                    case 7:
                        // update prof
                        System.out.println("Enter email: ");
                        String newEmail = scanner.nextLine();
                        System.out.println("Enter password: ");
                        String newPassword = scanner.nextLine();
                        System.out.println("Enter ful sl name: ");
                        String newFullName = scanner.nextLine();
                        System.out.println("Enter address: ");
                        String adress = scanner.nextLine();

                        if (loggedInUser != null) {
                            authService.updateProfile(loggedInUser, newEmail, adress , newPassword , newFullName );
                        }else{
                            System.out.println("youre not logged in.");
                        }
                        break;

                    case 10:
                        // Logout
                        loggedIn = false;
                        loggedInUser = null;
                        System.out.println("Logged out successfully.");
                        break;

                    case 11:
                        // Exit
                        System.out.println("Exiting...");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice, try again.");
                }
            } else {
                System.out.println("###########################################################");

                System.out.println("\n1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.println("4. list all users");

                System.out.print("Enter choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        // Registration
                        System.out.println("Enter email: ");
                        String email = scanner.nextLine();
                        System.out.println("Enter password: ");
                        String password = scanner.nextLine();
                        System.out.println("Enter full name: ");
                        String fullName = scanner.nextLine();
                        System.out.println("Enter address: ");
                        String address = scanner.nextLine();

                        authService.register(email, password, fullName, address);
                        break;

                    case 2:
                        // LoginString
                        System.out.println("Enter email: ");
                        email = scanner.nextLine();
                        System.out.println("Enter password: ");
                        password = scanner.nextLine();

                        loggedInUser = authService.login(email, password);
                        if (loggedInUser != null) {
                            loggedIn = true;
                            System.out.println("Logged in as " + loggedInUser.getEmail());
                        } else {
                            System.out.println("Invalid credentials, please try again.");
                        }
                        break;
                    case 3:
                        // Exit
                        System.out.println("Exiting...");
                        scanner.close();
                        break;
                    case 4:
                         System.out.println("Listing all users...");

                        Map<String, User> allUsers = userRepository.getAllUsers();

                        for (Map.Entry<String, User> entry : allUsers.entrySet()) {
                            User user = entry.getValue();
                            System.out.println("Email: " + entry.getKey());
                            System.out.println("Full Name: " + user.getFullName());
                            System.out.println("Address: " + user.getAddress());
                            System.out.println("Password: " + user.getPassword());
                            System.out.println("ID: " + user.getId());
                            System.out.println("---------------------------");
                        }

                        break;

                    default:
                        System.out.println("Invalid choice, try again.");
                }
            }
        }
    }
}

