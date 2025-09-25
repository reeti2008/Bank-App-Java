import java.util.*;

// Step 1: BankAccount class (represents a single account)
class BankAccount {
    private String name;       // customer's name
    private String accountId;  // unique ID for account
    private double balance;    // balance of account

    // Constructor: called when new account is created
    public BankAccount(String name, double initialDeposit) {
        this.name = name;
        // Generate unique 6-character account ID
        this.accountId = UUID.randomUUID().toString().substring(0, 6);
        this.balance = initialDeposit;
    }

    // Getter methods (to read private variables)
    public String getAccountId() {
        return accountId;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: ₹" + amount);
        } else {
            System.out.println(" Invalid deposit amount!");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Successfully withdrawn: ₹" + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }
}

// 🏦 Step 2: Main Bank Application
public class BankApp {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<BankAccount> accounts = new ArrayList<>(); // stores all accounts

    // Step 3: Find account by accountId
    public static BankAccount findAccount(String accountId) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountId().equals(accountId)) {
                return acc; // return account if found
            }
        }
        return null; // if not found
    }

    public static void main(String[] args) {
        // Infinite loop to keep showing menu
        while (true) {
            System.out.println("\nWelcome to Java Bank!");
            System.out.println("1. Create new account");
            System.out.println("2. Login to existing account");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear input buffer

            switch (choice) {
                // ✅ Option 1: Create new account
                case 1:
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter initial deposit: ₹");
                    double deposit = sc.nextDouble();
                    BankAccount newAcc = new BankAccount(name, deposit);
                    accounts.add(newAcc); // add account to list
                    System.out.println("Account created successfully!");
                    System.out.println("Your Account ID: " + newAcc.getAccountId());
                    break;

                // ✅ Option 2: Login to existing account
                case 2:
                    System.out.print("Enter your Account ID: ");
                    String accId = sc.nextLine();
                    BankAccount acc = findAccount(accId);

                    if (acc == null) {
                        System.out.println("No account found with this ID!");
                    } else {
                        System.out.println("Welcome back, " + acc.getName() + "!");
                        // Submenu for account actions
                        while (true) {
                            System.out.println("\n1. Check Balance");
                            System.out.println("2. Deposit");
                            System.out.println("3. Withdraw");
                            System.out.println("4. Logout");
                            System.out.print("Choose: ");
                            int op = sc.nextInt();

                            switch (op) {
                                case 1:
                                    System.out.println("Balance: ₹" + acc.getBalance());
                                    break;
                                case 2:
                                    System.out.print("Enter amount to deposit: ₹");
                                    double amtD = sc.nextDouble();
                                    acc.deposit(amtD);
                                    break;
                                case 3:
                                    System.out.print("Enter amount to withdraw: ₹");
                                    double amtW = sc.nextDouble();
                                    acc.withdraw(amtW);
                                    break;
                                case 4:
                                    System.out.println("Logged out successfully.");
                                    break;
                                default:
                                    System.out.println("Invalid choice!");
                            }
                            if (op == 4) break; // exit loop when logout
                        }
                    }
                    break;

                // ✅ Option 3: Exit program
                case 3:
                    System.out.println("Thank you for using Java Bank. Goodbye!");
                    return; // exit main method

                // ❌ Invalid input
                default:
                    System.out.println("Invalid choice, try again!");
            }
        }
    }
}