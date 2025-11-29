import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n====== Banking Management System ======");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. View All Accounts");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter your name: ");
                    sc.nextLine(); 
                    String name = sc.nextLine();
                    System.out.print("Enter initial balance: ");
                    double balance = sc.nextDouble();

                    Account acc = bank.createAccount(name, balance);
                    System.out.println("Account Created Successfully!");
                    System.out.println("Your Account Number: " + acc.getAccountNumber());
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int accNum1 = sc.nextInt();
                    Account depositAcc = bank.findAccount(accNum1);

                    if (depositAcc != null) {
                        System.out.print("Enter Amount to Deposit: ");
                        double amt = sc.nextDouble();
                        depositAcc.deposit(amt);
                        System.out.println("Amount Deposited Successfully!");
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int accNum2 = sc.nextInt();
                    Account withdrawAcc = bank.findAccount(accNum2);

                    if (withdrawAcc != null) {
                        System.out.print("Enter Amount to Withdraw: ");
                        double amt = sc.nextDouble();

                        if (withdrawAcc.withdraw(amt)) {
                            System.out.println("Withdrawal Successful!");
                        } else {
                            System.out.println("Insufficient Balance!");
                        }
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    int accNum3 = sc.nextInt();
                    Account checkAcc = bank.findAccount(accNum3);

                    if (checkAcc != null) {
                        System.out.println("Balance: " + checkAcc.getBalance());
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 5:
                    System.out.println("\n--- All Accounts ---");
                    for (Account a : bank.getAllAccounts()) {
                        System.out.println(a);
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using the Banking System!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Option!");
            }
        }
    }
}

