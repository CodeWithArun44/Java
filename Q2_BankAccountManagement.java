class BankAccountManagement {
    int accountNumber;
    double balance;
    static double interestRate = 6.0;

    BankAccountManagement(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest(balance));
        System.out.println();
    }

    static double calculateInterest(double amount) {
        return amount * interestRate / 100;
    }

    public static void main(String[] args) {
        BankAccountManagement a1 = new BankAccountManagement(1001, 10000);
        BankAccountManagement a2 = new BankAccountManagement(1002, 20000);

        System.out.println("Interest rate: " + interestRate + "%");
        a1.display();
        a2.display();

        interestRate = 7.5;
        System.out.println("Revised interest rate: " + interestRate + "%");
        a1.display();
        a2.display();
    }
}
