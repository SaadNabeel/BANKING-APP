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
private static void depositMoney() {

    BankAccount account = getAccount();

    if (account != null) {
        System.out.print("Enter deposit amount: ");
        double amount = scanner.nextDouble();

        account.deposit(amount);
        log("Deposit: " + amount + " Taka to " + account.getAccountNumber());

        System.out.println("Deposit successful.");
    }
}
private static void withdrawMoney() {

    BankAccount account = getAccount();

    if (account != null) {
        System.out.print("Enter withdrawal amount: ");
        double amount = scanner.nextDouble();

        account.withdraw(amount);
        log("Withdrawal: " + amount + " Taka from " + account.getAccountNumber());

        System.out.println("Withdrawal processed.");
    }
}

private static void checkBalance() {

    BankAccount account = getAccount();

    if (account != null) {
        account.displayAccountInfo();
    }
}
private static void viewAllAccounts() {

    if (accounts.isEmpty()) {
        System.out.println("No accounts available.");
        return;
    }

    System.out.println("\n--- All Accounts ---");

    for (BankAccount account : accounts.values()) {
        account.displayAccountInfo();
    }
}
public class BankingApp {

    private static void transferMoney() {

        System.out.print("Enter Sender Account Number: ");
        String senderAcc = scanner.nextLine();

        System.out.print("Enter Receiver Account Number: ");
        String receiverAcc = scanner.nextLine();

        BankAccount sender = accounts.get(senderAcc);
        BankAccount receiver = accounts.get(receiverAcc);

        if (sender == null || receiver == null) {
            System.out.println("Invalid account number(s)!");
            return;
        }

        System.out.print("Enter transfer amount: ");
        double amount = scanner.nextDouble();

        if (amount > 0 && sender.getBalance() >= amount) {
            sender.withdraw(amount);
            receiver.deposit(amount);
            log("Transfer: + amount + Taka from + senderAcc + to + receiverAcc");
            System.out.println("Transfer successful!");
        } else {
            System.out.println("Transfer failed. Check balance and amount.");
        }
    }
}
private static void updateAccountHolder() {

    BankAccount account = getAccount();

    if (account != null) {

        System.out.print("Enter new Account Holder Name: ");
        String newName = scanner.nextLine();

        log("Account updated: + account.getAccountNumber() + name changed from "
            + account.getAccountHolder() + " to " + newName);

        account.setAccountHolder(newName);
        System.out.println("Account holder name updated successfully!");
    }
}
private static void closeAccount() {

    System.out.print("Enter Account Number to close: ");
    String accNumber = scanner.nextLine();

    if (accounts.remove(accNumber) != null) {
        log("Account closed: + accNumber");
        System.out.println("Account closed successfully!");
    } else {
        System.out.println("Account not found!");
    }
}

private static void closeAccount() {

    System.out.print("Enter Account Number to close: ");
    String accNumber = scanner.nextLine();

    if (accounts.remove(accNumber) != null) {
        log("Account closed: + accNumber");
        System.out.println("Account closed successfully!");
    } else {
        System.out.println("Account not found!");
    }
}

private static void loadAccounts() {

    try (BufferedReader br = new BufferedReader(new FileReader(ACCOUNT_FILE))) {

        String line;

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            if (data.length == 3) {

                String accNum = data[0];
                String accHolder = data[1];
                double balance = Double.parseDouble(data[2]);

                accounts.put(accNum, new BankAccount(accNum, accHolder, balance));
            }
        }
    } catch (IOException e) {
        System.out.println("No existing account data found, starting fresh.");
    }
}
private static void saveAccounts() {

    try (BufferedWriter bw = new BufferedWriter(new FileWriter(ACCOUNT_FILE))) {

        for (BankAccount account : accounts.values()) {

            bw.write(account.toFileString());
            bw.newLine();
        }

    } catch (IOException e) {
        System.out.println("Error saving accounts.");
    }
}
private static void log(String message) {

    try (BufferedWriter bw = new BufferedWriter(new FileWriter(LOG_FILE, true))) {

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

        bw.write("[" + timestamp + "] " + message);
        bw.newLine();

    } catch (IOException e) {
        System.out.println("Error writing log.");
    }
}
private static BankAccount getAccount() {

System.out.print("Enter Account Number: ");

String accNumber = scanner.nextLine();

BankAccount accoun = accounts.get(accNumber);

if (account == null) {

System.out.println("Account not found!");

}

return account;

}

}