package BankApplication;

import java.util.Scanner;

class SBIAccount extends Account {
    
    public int balance=1000;
    
    public SBIAccount(String name, String accountType, int age, String fatherName, String address, long phoneNumber) {
        super(name, accountType, age, fatherName, address, phoneNumber);
    }

    Scanner scanner = new Scanner(System.in);

    // Deposit method
    public void deposit() {
        System.out.print("Enter deposit amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        if (amount >= 10) {
            balance += amount;
            System.out.println("Deposited Successfully. Current Balance: " + balance);
        } else {
            System.out.println("Deposit amount should be at least 10.");
        }
    }

    // Withdraw method
    public void withdraw() {
        System.out.print("Enter withdraw amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdraw Successful. Current Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance.");
        }
    }

    // Check balance
    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

// Main Bank class
public class BankApplication  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SBIAccount account = null;

        while (true) {
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
            System.out.println("1. New Account : ");
            System.out.println("2.Deposit: ");
            System.out.println("3.Withdraw: ");
            System.out.println("4.Check Balance: ");
            System.out.println("............................................. ");
            System.out.print("Enter choice: ");
            
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Scanner ss=new Scanner(System.in);
                    System.out.print("Enter Name: ");
                    String name = ss.nextLine();

                    System.out.print("Enter Account Type: ");
                    String type = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Father Name: ");
                    String father = sc.nextLine();

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    long phone = sc.nextLong();
                    sc.nextLine(); // consume newline

                    System.out.println("Account created successfully!!!!!!!!!!");
                    Account a=new Account(name,type,age,father,address,phone);
                    a.showDetails();
                    break;

                case 2:
                    if (account != null) Account.deposit();
                    else System.out.println("No account found. Create an account first.");
                    break;

                case 3:
                    if (account != null) account.withdraw();
                    else System.out.println("No account found. Create an account first.");
                    break;

                case 4:
                    if (account != null) account.checkBalance();
                    else System.out.println("No account found. Create an account first.");
                    break;

                default:
                    System.out.println("Invalid Option.");
            }
        }
    }
}
