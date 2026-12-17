class ShoppingCart {
    String customerName;
    int cartProducts;
    static int totalProducts = 0;

    ShoppingCart(String customerName) {
        this.customerName = customerName;
        this.cartProducts = 0;
    }

    void addProducts(int count) {
        cartProducts += count;
        totalProducts += count;
    }

    void display() {
        System.out.println("Customer: " + customerName);
        System.out.println("Products in cart: " + cartProducts);
    }

    public static void main(String[] args) {
        ShoppingCart c1 = new ShoppingCart("Arun");
        ShoppingCart c2 = new ShoppingCart("Bala");
        ShoppingCart c3 = new ShoppingCart("Charan");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        c1.display();
        c2.display();
        c3.display();

        System.out.println("Total products in all carts: " + ShoppingCart.totalProducts);
    }
}
