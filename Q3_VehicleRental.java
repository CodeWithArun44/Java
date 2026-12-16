class Vehicle {
    protected String registrationNumber;
    protected String brand;
    protected double rentPerDay;

    Vehicle() {
        System.out.println("Vehicle default constructor");
        registrationNumber = "Not assigned";
        brand = "Not assigned";
        rentPerDay = 0;
    }

    Vehicle(String registrationNumber, String brand, double rentPerDay) {
        System.out.println("Vehicle parameterized constructor");
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    Vehicle(Vehicle other) {
        System.out.println("Vehicle copy constructor");
        this.registrationNumber = other.registrationNumber;
        this.brand = other.brand;
        this.rentPerDay = other.rentPerDay;
    }
}

class Car extends Vehicle {
    private int seats;
    private boolean ac;

    Car() {
        super();
        System.out.println("Car default constructor");
        seats = 0;
        ac = false;
    }

    Car(String registrationNumber, String brand, double rentPerDay,
        int seats, boolean ac) {
        super(registrationNumber, brand, rentPerDay);
        System.out.println("Car parameterized constructor");
        this.seats = seats;
        this.ac = ac;
    }

    Car(Car other) {
        super(other);
        System.out.println("Car copy constructor");
        this.seats = other.seats;
        this.ac = other.ac;
    }

    double calculateRent(int days) {
        double total = rentPerDay * days;
        return ac ? total * 1.10 : total;
    }

    void display(int days) {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Rent for " + days + " days: " + calculateRent(days));
    }
}

public class Q3_VehicleRental {
    public static void main(String[] args) {
        System.out.println("Creating fully specified car:");
        Car first = new Car("TN01AB1234", "Toyota", 2000, 5, true);

        System.out.println("\\nCreating placeholder car:");
        Car placeholder = new Car();

        System.out.println("\\nCloning car for another branch:");
        Car clone = new Car(first);

        System.out.println("\\nCar details and rent:");
        clone.display(3);
    }
}

// Comment: Vehicle setup runs first because Java executes the superclass
// constructor through super() before executing the subclass constructor body.
