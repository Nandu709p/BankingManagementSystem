public class Account {
    private static int counter = 1000;
    private int accountNumber;
    private String name;
    private double balance;

    public Account(String name, double initialBalance) {
        this.accountNumber = ++counter;
        this.name = name;
        this.balance = initialBalance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber +
               ", Name: " + name +
               ", Balance: " + balance;
    }
}

