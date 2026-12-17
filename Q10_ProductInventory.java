class ProductInventory {
    int productId;
    String name;
    double price;
    static double taxPercentage;

    static {
        taxPercentage = 18.0;
        System.out.println("Inventory system loaded. Tax: " + taxPercentage + "%");
    }

    ProductInventory(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    static double finalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Final Price: " + finalPrice(price));
        System.out.println();
    }

    public static void main(String[] args) {
        ProductInventory p1 = new ProductInventory(1, "Keyboard", 1000);
        ProductInventory p2 = new ProductInventory(2, "Mouse", 500);

        System.out.println("Before tax revision:");
        p1.display();
        p2.display();

        taxPercentage = 12.0;
        System.out.println("After tax revision:");
        p1.display();
        p2.display();

        System.out.println("Final price of Rs. 2000: "
                + ProductInventory.finalPrice(2000));
    }
}
