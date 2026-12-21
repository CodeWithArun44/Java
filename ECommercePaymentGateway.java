abstract class Payment {
    final String transactionId;
    double amount;

    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    boolean validate() {
        return amount > 0;
    }

    abstract void processPayment();
}

class CreditCardPayment extends Payment {
    CreditCardPayment(String id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        if (validate()) {
            System.out.println("Credit Card payment processed: " + amount);
        } else {
            System.out.println("Invalid amount");
        }
    }
}

class UPIPayment extends Payment {
    UPIPayment(String id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        if (validate()) {
            System.out.println("UPI payment processed: " + amount);
        } else {
            System.out.println("Invalid amount");
        }
    }
}

class NetBankingPayment extends Payment {
    NetBankingPayment(String id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        if (validate()) {
            System.out.println("Net Banking payment processed: " + amount);
        } else {
            System.out.println("Invalid amount");
        }
    }
}

public class ECommercePaymentGateway {
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment("T101", 2500);
        Payment p2 = new UPIPayment("T102", 1000);
        Payment p3 = new NetBankingPayment("T103", 3500);

        p1.processPayment();
        p2.processPayment();
        p3.processPayment();
    }
}
