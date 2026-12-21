abstract class BankAccount {
    final int accountNumber;
    final double MINIMUM_BALANCE = 1000;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(int number, double balance) {
        super(number, balance);
    }

    void withdraw(double amount) {
        if (balance - amount >= MINIMUM_BALANCE) {
            balance -= amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance must be maintained");
        }
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(int number, double balance) {
        super(number, balance);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Current account withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class SecureBankingSystem {
    public static void main(String[] args) {
        BankAccount a1 = new SavingsAccount(1001, 5000);
        BankAccount a2 = new CurrentAccount(1002, 3000);

        a1.deposit(1000);
        a1.withdraw(2000);
        a1.displayBalance();

        System.out.println();
        a2.deposit(500);
        a2.withdraw(4000);
        a2.displayBalance();
    }
}
