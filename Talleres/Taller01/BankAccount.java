package Talleres.Taller01;

public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount() {
        accountNumber = "";
        accountHolder = "";
        balance = 0.0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public boolean setAccountHolder(String accountHolder) {
        if (!accountHolder.isEmpty()) {
            this.accountHolder = accountHolder;
            return true;
        }

        return false;
    }

    public boolean setAccountNumber(String accountNumber) {
        if (this.accountNumber.isEmpty() && !accountNumber.isEmpty()) {
            this.accountNumber = accountNumber;
            return true;
        }

        return false;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }

        return false;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }

        return false;
    }
}