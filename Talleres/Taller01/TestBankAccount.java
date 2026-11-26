package Talleres.Taller01;

public class TestBankAccount {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        System.out.println("Account number: " + account.getAccountNumber());
        System.out.println("Account holder: " + account.getAccountHolder());
        System.out.println("Initial balance: " + account.getBalance());

        System.out.println();

        System.out.println("Set account number: "
                + account.setAccountNumber("123456"));

        System.out.println("Set account holder: "
                + account.setAccountHolder("Maria"));

        System.out.println();

        System.out.println("Valid deposit: "
                + account.deposit(100000));

        System.out.println("Balance: " + account.getBalance());

        System.out.println("Invalid deposit: "
                + account.deposit(-50000));

        System.out.println("Balance: " + account.getBalance());

        System.out.println();

        System.out.println("Valid withdrawal: "
                + account.withdraw(30000));

        System.out.println("Balance: " + account.getBalance());

        System.out.println("Withdrawal greater than balance: "
                + account.withdraw(1000000));

        System.out.println("Balance: " + account.getBalance());

        System.out.println("Invalid withdrawal: "
                + account.withdraw(-10000));

        System.out.println("Balance: " + account.getBalance());
    }
}
