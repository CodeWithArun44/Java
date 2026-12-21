abstract class Vehicle {
    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRental(int days);

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Amount: " + calculateRental(2));
    }
}

class Car extends Vehicle {
    Car(String number, double rate) {
        super(number, rate);
    }

    double calculateRental(int days) {
        return rentalRate * days + 500;
    }
}

class Bike extends Vehicle {
    Bike(String number, double rate) {
        super(number, rate);
    }

    double calculateRental(int days) {
        return rentalRate * days;
    }
}

public class VehicleRentalApplication {
    public static void main(String[] args) {
        Vehicle v1 = new Car("TN01AB1234", 1500);
        Vehicle v2 = new Bike("TN02CD5678", 500);

        v1.display();
        v2.display();
    }
}
