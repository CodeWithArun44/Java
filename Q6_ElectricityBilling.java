class ElectricityBilling {
    int consumerNumber;
    double units;
    static double rate = 5.50;

    ElectricityBilling(int consumerNumber, double units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    static double calculateBill(double units) {
        return units * rate;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units: " + units);
        System.out.println("Bill Amount: Rs. " + calculateBill(units));
        System.out.println();
    }

    public static void main(String[] args) {
        ElectricityBilling c1 = new ElectricityBilling(501, 100);
        ElectricityBilling c2 = new ElectricityBilling(502, 150);

        System.out.println("Old rate: Rs. " + rate);
        c1.display();
        c2.display();

        rate = 6.25;
        System.out.println("New rate: Rs. " + rate);
        c1.display();
        c2.display();
    }
}
