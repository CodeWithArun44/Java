// =========================================================================
// PART 1: Demonstrating Initialization Order & The Constructor Override Bug
// =========================================================================
class Vehicle {
    static {
        System.out.println("[1] Vehicle: Static Initializer Block (runs ONCE when Vehicle class loads)");
    }

    {
        System.out.println("[3] Vehicle: Instance Initializer Block (runs BEFORE Vehicle constructor body)");
    }

    public Vehicle(String type) {
        System.out.println("[4] Vehicle(String): Constructor started with type = " + type);
        System.out.print("    -> Calling describe() from Vehicle constructor: ");
        describe(); // DANGEROUS: Polymorphic call dispatches to Car.describe() BEFORE Car initializes!
        System.out.println("[5] Vehicle(String): Constructor finished");
    }

    public void describe() {
        System.out.println("Vehicle generic description");
    }
}

class Car extends Vehicle {
    // Child fields initialized after super(...) completes
    private int doors = 4;
    private String fuelType;

    static {
        System.out.println("[2] Car: Static Initializer Block (runs ONCE when Car class loads, after Vehicle static)");
    }

    {
        fuelType = "Petrol";
        System.out.println("[6] Car: Instance Initializer Block (runs AFTER super() finishes; sets fuelType = " + fuelType + ")");
    }

    public Car() {
        this(4); // Chains to Car(int)
        System.out.println("[8] Car(): No-arg Constructor body finished");
    }

    public Car(int doors) {
        super("Generic"); // Must execute first before any Car instance blocks or field initializers!
        this.doors = doors;
        System.out.println("[7] Car(int): Parameterized Constructor body finished (doors = " + this.doors + ")");
    }

    @Override
    public void describe() {
        // On first call (from Vehicle constructor), Car's field initializers have NOT run yet!
        // Thus doors == 0 and fuelType == null.
        System.out.println("Car [doors=" + doors + ", fuelType=" + fuelType + "]");
    }
}

// =========================================================================
// PART 2: Refactored Safe Version (No Overridable Calls in Constructor)
// =========================================================================
class SafeVehicle {
    private final String type;

    public SafeVehicle(String type) {
        this.type = type;
        describeSelf(); // Safe: private/final helper cannot be overridden by child classes
    }

    private void describeSelf() {
        System.out.println("SafeVehicle initialized with type = " + type);
    }

    // Public overridable method is called by clients AFTER object construction finishes
    public void describe() {
        System.out.println("SafeVehicle [type=" + type + "]");
    }
}

class SafeCar extends SafeVehicle {
    private final int doors;
    private final String fuelType;

    public SafeCar() {
        this(4);
    }

    public SafeCar(int doors) {
        super("Generic");
        this.doors = doors;
        this.fuelType = "Petrol";
    }

    @Override
    public void describe() {
        System.out.println("SafeCar [doors=" + doors + ", fuelType=" + fuelType + "]");
    }
}

// =========================================================================
// Main Runner
// =========================================================================
public class InitializationOrderTracer {
    public static void main(String[] args) {
        System.out.println("=== PART 1: Running new Car() FIRST TIME ===");
        Car c1 = new Car();
        System.out.print("Calling c1.describe() AFTER construction finishes: ");
        c1.describe();

        System.out.println("\n=== PART 1: Running new Car() SECOND TIME (Static blocks skipped!) ===");
        Car c2 = new Car();

        System.out.println("\n=== PART 2: Refactored SafeCar (Bug Eliminated) ===");
        SafeCar safeCar = new SafeCar();
        System.out.print("Calling safeCar.describe() AFTER construction finishes: ");
        safeCar.describe();
    }
}