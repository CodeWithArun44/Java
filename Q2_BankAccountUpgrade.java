class BankAccount {
    protected long accountNumber;
    protected String holderName;
    protected double balance;

    BankAccount(long accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    BankAccount(BankAccount other) {
        this(other.accountNumber, other.holderName, other.balance);
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;
    private double minimumBalance;

    SavingsAccount(BankAccount source, double interestRate, double minimumBalance) {
        super(source);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (balance - amount < minimumBalance) {
            System.out.println("Withdrawal rejected: minimum balance must be maintained.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful: " + amount);
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest credited: " + interest);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class Q2_BankAccountUpgrade {
    public static void main(String[] args) {
        BankAccount existing = new BankAccount(123456789L, "Meena", 10000);
        SavingsAccount savings = new SavingsAccount(existing, 5, 3000);

        savings.display();
        System.out.println("\\nTrying successful withdrawal:");
        savings.withdraw(2000);
        System.out.println("\\nTrying rejected withdrawal:");
        savings.withdraw(6000);
        savings.creditInterest();

        System.out.println("\\nFinal account details:");
        savings.display();
    }
}
