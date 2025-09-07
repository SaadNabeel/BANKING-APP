import java.io.*;

import java.text.SimpleDateFormat;

import java.util.*;

class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }
        public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }
    public String toFileString() {
    return accountNumber + "," + accountHolder + "," + balance;
}

public void displayAccountInfo() {
    System.out.println(" --- Account Info -----");
    System.out.println("Account Number : " + accountNumber);
    System.out.println("Account Holder: " + accountHolder);
    System.out.println("Balance : " + balance + " Rupee");
    System.out.println("--------");
}
}
public class BankingApp {

    private static HashMap<String, BankAccount> accounts = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    private static final String ACCOUNT_FILE = "accounts.txt";
    private static final String LOG_FILE = "transactions.log";

    public static void main(String[] args) {

        loadAccounts();
        log("=== New session started ===");

        while (true) {
            System.out.println("\n=== Banking Management System ===");
            System.out.println("1. Open Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. View All Accounts");
            System.out.println("6. Transfer Money");
            System.out.println("7. Update Account Holder Name");
            System.out.println("8. Close Account");
            System.out.println("9. Exit");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {

    case 1 -> openAccount();
    case 2 -> depositMoney();
    case 3 -> withdrawMoney();
    case 4 -> checkBalance();
    case 5 -> viewAllAccounts();
    case 6 -> transferMoney();
    case 7 -> updateAccountHolder();
    case 8 -> closeAccount();
    case 9 -> {
        saveAccounts();
        log("=== Session closed ===\n");
        System.out.println("Thank you for using Banking Management System!");
        System.exit(0);
    }
    default -> System.out.println("Invalid choice, try again.");
         }
        }
    }
private static void openAccount() {

    System.out.print("Enter Account Number: ");
    String accNumber = scanner.nextLine();

    if (accounts.containsKey(accNumber)) {
        System.out.println("Account already exists!");
        return;
    }

    System.out.print("Enter Account Holder Name: ");
    String accHolder = scanner.nextLine();

    BankAccount newAccount = new BankAccount(accNumber, accHolder, 0.0);
    accounts.put(accNumber, newAccount);

    log("Account opened: " + accNumber + " (" + accHolder + ")");
    System.out.println("Account created successfully!");
}
