import java.util.HashMap;
import java.util.Scanner;

// Account class
class Account {
    private int accountNumber;
    private String holderName;
    private double balance;

    public Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void display() {
        System.out.println("Account No: " + accountNumber +
                ", Holder: " + holderName +
                ", Balance: " + balance);
    }
}

// Bank class (manages accounts using HashMap)
class Bank {
    private HashMap<Integer, Account> accounts = new HashMap<>();

    public void createAccount(int accNo, String name, double initialBalance) {
        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists!");
        } else {
            Account acc = new Account(accNo, name, initialBalance);
            accounts.put(accNo, acc);
            System.out.println("Account created successfully!");
        }
    }

    public void deposit(int accNo, double amount) {
        Account acc = accounts.get(accNo);
        if (acc != null) {
            acc.deposit(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    public void withdraw(int accNo, double amount) {
        Account acc = accounts.get(accNo);
        if (acc != null) {
            acc.withdraw(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    public void transfer(int fromAcc, int toAcc, double amount) {
        Account sender = accounts.get(fromAcc);
        Account receiver = accounts.get(toAcc);

        if (sender != null && receiver != null) {
            if (sender.getBalance() >= amount) {
                sender.withdraw(amount);
                receiver.deposit(amount);
                System.out.println("Transferred " + amount + " from " +
                        fromAcc + " to " + toAcc);
            } else {
                System.out.println("Insufficient balance for transfer!");
            }
        } else {
            System.out.println("Invalid account number(s)!");
        }
    }

    public void display(int accNo) {
        Account acc = accounts.get(accNo);
        if (acc != null) {
            acc.display();
        } else {
            System.out.println("Account not found!");
        }
    }
}

// Main class
public class MiniBankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n--- Mini Banking System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Display Account");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();
                    bank.createAccount(accNo, name, bal);
                    break;

                case 2:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();
                    System.out.print("Enter Deposit Amount: ");
                    double dep = sc.nextDouble();
                    bank.deposit(accNo, dep);
                    break;

                case 3:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();
                    System.out.print("Enter Withdraw Amount: ");
                    double wd = sc.nextDouble();
                    bank.withdraw(accNo, wd);
                    break;

                case 4:
                    System.out.print("Enter Sender Account No: ");
                    int from = sc.nextInt();
                    System.out.print("Enter Receiver Account No: ");
                    int to = sc.nextInt();
                    System.out.print("Enter Transfer Amount: ");
                    double amt = sc.nextDouble();
                    bank.transfer(from, to, amt);
                    break;

                case 5:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();
                    bank.display(accNo);
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
