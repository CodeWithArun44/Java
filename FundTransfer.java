class FundTransfer
{
    double balance = 10000;
    void transfer(long accountno, double amount)
    {
        System.out.println("\nNEFT Transfer");
        System.out.println("Account Number: " + accountno);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Transaction Fee: Rs.0");
        balance = balance - amount;
        System.out.println("Remaining Balance: Rs." + balance);
    }
    void transfer(String upiid, double amount)
    {
        System.out.println("\nUPI Transfer");
        if(amount > 100000)
        {
            System.out.println("Transfer Rejected: Exceeds 1 Lakh");
        }
        else if(amount <= 0)
        {
            System.out.println("Invalid Amount");
        }
        else if(amount > balance)
        {
            System.out.println("Insufficient Balance");
        }
        else
        {
            balance = balance - amount;
            System.out.println("UPI ID: " + upiid);
            System.out.println("Amount: Rs." + amount);
            System.out.println("Transfer Successful");
            System.out.println("Remaining Balance: Rs." + balance);
        }
    }
    void transfer(long accountno, double amount, boolean isimmediate)
    {
        if(isimmediate)
        {
            double fee = 5;
            double gst = fee * 18 / 100;
            double totalfee = fee + gst;
            System.out.println("\nIMPS Transfer");
            if(amount <= 0 || amount + totalfee > balance)
            {
                System.out.println("Insufficient Balance or Invalid Amount");
            }
            else
            {
                balance = balance - amount - totalfee;
                System.out.println("Account Number: " + accountno);
                System.out.println("Amount: Rs." + amount);
                System.out.println("Transaction Fee: Rs." + fee);
                System.out.println("GST: Rs." + gst);
                System.out.println("Total Fee: Rs." + totalfee);
                System.out.println("Transfer Successful");
                System.out.println("Remaining Balance: Rs." + balance);
            }
        }
        else
        {
            transfer(accountno, amount);
        }
    }
    void transfer(String mobileno, int amount)
    {
        System.out.println("\nMobile Wallet Transfer");
        System.out.println("Mobile Number: " + mobileno);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Transfer Successful");
    }
    public static void main(String[] args)
    {
        FundTransfer f = new FundTransfer();
        f.transfer(123456789L, 2000.0);
        f.transfer("zoro@upi", 3000.0);
        f.transfer(987654321L, 1000.0, true);
        f.transfer("9876543210", 500);
    }
}