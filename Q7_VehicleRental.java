class VehicleRental {
    String registrationNumber;
    String vehicleType;
    static int totalVehicles = 0;

    VehicleRental(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }

    static boolean sameCategory(VehicleRental v1, VehicleRental v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
    }

    public static void main(String[] args) {
        VehicleRental v1 = new VehicleRental("TN01AB1234", "Car");
        VehicleRental v2 = new VehicleRental("TN02CD5678", "Bike");
        VehicleRental v3 = new VehicleRental("TN03EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();

        System.out.println("Total Vehicles: " + VehicleRental.totalVehicles);
        System.out.println("v1 and v3 same category: " + VehicleRental.sameCategory(v1, v3));
        System.out.println("v1 and v2 same category: " + VehicleRental.sameCategory(v1, v2));
    }
}
