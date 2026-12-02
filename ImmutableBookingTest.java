import java.util.Arrays;

final class Booking {
    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    // Primary constructor with defensive copy of the incoming array
    public Booking(String guestName, int roomNumber, String[] services) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        // Defensive copy: stores a new array so external changes don't affect this object
        this.services = (services != null) ? Arrays.copyOf(services, services.length) : new String[0];
    }

    // Copy constructor creating a completely independent Booking
    public Booking(Booking other) {
        this(other.guestName, other.roomNumber, other.services);
    }

    public String getGuestName() {
        return guestName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    // Getter returns a defensive copy, never exposing the internal array reference
    public String[] getServices() {
        return Arrays.copyOf(services, services.length);
    }

    @Override
    public String toString() {
        return "Booking[guestName='" + guestName + "', roomNumber=" + roomNumber
                + ", services=" + Arrays.toString(services) + "]";
    }
}

public class ImmutableBookingTest {
    public static void main(String[] args) {
        // Initial external array
        String[] initialServices = {"Breakfast", "Spa", "Airport Pickup"};

        // Create original booking
        Booking originalBooking = new Booking("Karthik Subramanian", 405, initialServices);

        // Create an independent copy using the copy constructor
        Booking copiedBooking = new Booking(originalBooking);

        System.out.println("=== Initial State ===");
        System.out.println("Original : " + originalBooking);
        System.out.println("Copy     : " + copiedBooking);

        // Attempt 1: Mutate the original external array passed to the constructor
        System.out.println("\n=== Attempt 1: Modifying external 'initialServices' array ===");
        initialServices[0] = "HACKED_FREE_SUITE";
        initialServices[1] = "UNLIMITED_MINIBAR";
        System.out.println("External array now : " + Arrays.toString(initialServices));
        System.out.println("Original Booking   : " + originalBooking + "  <-- UNCHANGED");

        // Attempt 2: Mutate the array returned by getServices()
        System.out.println("\n=== Attempt 2: Modifying array returned by getServices() ===");
        String[] leakedServices = originalBooking.getServices();
        leakedServices[2] = "UNAUTHORIZED_HELICOPTER";
        System.out.println("Getter array now   : " + Arrays.toString(leakedServices));
        System.out.println("Original Booking   : " + originalBooking + "  <-- UNCHANGED");

        // Verify Copy Constructor independence
        System.out.println("\n=== Copy Constructor Verification ===");
        System.out.println("Copied Booking     : " + copiedBooking + "  <-- INDEPENDENT & UNCHANGED");
        System.out.println("Same array reference? " + (originalBooking.getServices() == copiedBooking.getServices()));
    }
}