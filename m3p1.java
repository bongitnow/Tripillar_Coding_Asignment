//create a class BankAccount with attributes accountNumber and balance, and methods deposit and withdraw.Use encapsulation
import java.util.Scanner;
public class m3p1 {
    private String accountNumber;
    private double balance;

    public m3p1(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient funds.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter account number:");
        String accNum = sc.nextLine();
        System.out.println("Enter initial balance:");
        double initialBalance = sc.nextDouble();

        m3p1 account = new m3p1(accNum, initialBalance);
        
        System.out.println("Account created with number: " + account.getAccountNumber() + " and balance: " + account.getBalance());

        System.out.println("Enter amount to deposit:");
        double depositAmount = sc.nextDouble();
        account.deposit(depositAmount);
        
        System.out.println("Current balance: " + account.getBalance());

        System.out.println("Enter amount to withdraw:");
        double withdrawAmount = sc.nextDouble();
        account.withdraw(withdrawAmount);
        
        System.out.println("Current balance: " + account.getBalance());

        sc.close();
    }
}
