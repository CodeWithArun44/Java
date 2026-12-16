class Product {
    protected int id;
    protected String name;
    protected double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    protected int warrantyMonths;
    protected String brand;

    ElectronicProduct(int id, String name, double price,
                     int warrantyMonths, String brand) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    @Override
    double finalPrice() {
        return super.finalPrice() * 1.18; // Adds 18% GST to the product price.
    }
}

class Smartphone extends ElectronicProduct {
    private int ram;
    private int storage;
    private int battery;
    private double exchangeDiscount;

    Smartphone(int id, String name, double price, int warrantyMonths,
               String brand, int ram, int storage, int battery,
               double exchangeDiscount) {
        super(id, name, price, warrantyMonths, brand);
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    @Override
    double finalPrice() {
        // Product returns base price; ElectronicProduct adds GST;
        // Smartphone then subtracts the flat exchange discount.
        return super.finalPrice() - exchangeDiscount;
    }

    void display() {
        System.out.println("Product ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");
        System.out.println("Final Price: " + finalPrice());
    }
}

public class Q5_OnlineShoppingProductChain {
    public static void main(String[] args) {
        Smartphone phone = new Smartphone(
            501, "Galaxy Phone", 50000, 24, "Samsung",
            8, 256, 5000, 5000
        );
        phone.display();
    }
}
