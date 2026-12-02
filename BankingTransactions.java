import java.util.ArrayList;
import java.util.List;

class Account {
    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final List<String> transactionLog;

    public Account(String accountNumber, String holderName, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialBalance;
        this.transactionLog = new ArrayList<>();
        this.transactionLog.add(String.format("Account opened with initial balance: $%.2f", initialBalance));
    }

    // =========================================================================
    // Core Master Method (Single source of truth for validation, transfer & logging)
    // =========================================================================
    private void executeTransfer(double amount, Account to, String remark, boolean notifyBySms) {
        if (to == null) {
            throw new IllegalArgumentException("Destination account cannot be null.");
        }
        if (this == to) {
            throw new IllegalArgumentException("Cannot transfer funds to the same account.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive.");
        }
        if (this.balance < amount) {
            String failMsg = String.format("FAILED transfer of $%.2f to %s (%s) - Insufficient funds (Available: $%.2f)",
                    amount, to.holderName, to.accountNumber, this.balance);
            this.transactionLog.add(failMsg);
            throw new IllegalStateException(failMsg);
        }

        // Update balances atomically
        this.balance -= amount;
        to.balance += amount;

        // Format remark and notification tags
        String remarkTag = (remark != null && !remark.isBlank()) ? " | Remark: \"" + remark + "\"" : "";
        String smsTag = notifyBySms ? " [SMS Sent]" : "";

        // Record transaction log on both sender and receiver accounts
        this.transactionLog.add(String.format("SENT $%.2f to %s (%s)%s%s | New Balance: $%.2f",
                amount, to.holderName, to.accountNumber, remarkTag, smsTag, this.balance));

        to.transactionLog.add(String.format("RECEIVED $%.2f from %s (%s)%s | New Balance: $%.2f",
                amount, this.holderName, this.accountNumber, remarkTag, to.balance));

        if (notifyBySms) {
            System.out.printf("  >> [SMS ALERT to %s]: Debited $%.2f to %s. Avl Bal: $%.2f%n",
                    this.holderName, amount, to.holderName, this.balance);
        }
    }


    // 1. Standard transfer(double amount, Account to)
    public void transfer(double amount, Account to) {
        System.out.println("[Calling transfer(double, Account)]");
        transfer(amount, to, null); // Delegates to (double, Account, String)
    }

    // 2. Transfer with remark: transfer(double amount, Account to, String remark)
    public void transfer(double amount, Account to, String remark) {
        System.out.println("[Calling transfer(double, Account, String)]");
        executeTransfer(amount, to, remark, false);
    }

    // 3. Transfer with SMS alert: transfer(double amount, Account to, boolean notifyBySms)
    public void transfer(double amount, Account to, boolean notifyBySms) {
        System.out.println("[Calling transfer(double, Account, boolean)]");
        executeTransfer(amount, to, null, notifyBySms);
    }

    // 4. Reversed parameter order: transfer(Account to, double amount)
    public void transfer(Account to, double amount) {
        System.out.println("[Calling transfer(Account, double)]");
        transfer(amount, to); // Delegates to transfer(double, Account)
    }

    public void printStatement() {
        System.out.println("\n--- Statement for " + holderName + " (" + accountNumber + ") ---");
        System.out.printf("Current Balance: $%.2f%n", balance);
        for (String entry : transactionLog) {
            System.out.println("  * " + entry);
        }
    }
}

public class BankingTransactions {

    public static void main(String[] args) {
        Account alice = new Account("ACC-1001", "Alice Menon", 1000.00);
        Account bob = new Account("ACC-1002", "Bob Varghese", 500.00);

        System.out.println("=== Executing Valid Overloaded Transfers ===\n");

        // 1. transfer(double, Account) -> int 100 widens to double 100.0
        alice.transfer(100, bob);

        // 2. transfer(double, Account, String)
        alice.transfer(250.50, bob, "Rent split for December");

        // 3. transfer(double, Account, boolean)
        alice.transfer(150.00, bob, true);

        // 4. transfer(Account, double) -> reversed argument order
        bob.transfer(alice, 75.00);

        // 5. Validation check: Insufficient balance
        System.out.println("\n=== Testing Insufficient Balance Validation ===");
        try {
            alice.transfer(5000.00, bob, "Luxury car");
        } catch (IllegalStateException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        }

        // Print complete transaction histories
        alice.printStatement();
        bob.printStatement();
    }
}