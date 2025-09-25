import java.util.*; 

// Bank Account class (represents a single account)

class BankAccount {
    private String name; // customer's name 
    private String accountID; // unique ID for account 
    private double balance;  // balance of account 

    // Constructor: called when new account is created 
    public BankAccount(String name, double initialDeposit) {
        this.name = name;
        // Generate a unique 6-character account ID 
        this.accountID = UUID.randomUUID().toString().substring(0, 6);
        this.balance = initialDeposit;
    }

    // Getter method (to read private variables)
    public String getAccountId() {
        return accountID;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit money into account
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount; 
            System.out.println("Successfully deposited ₹ " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw Money from account
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount; 
            System.out.println("Successfully withdrew ₹ " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }
}

// Main Bank Application 
public class BankApp 