import java.math.BigDecimal;
import java.math.RoundingMode;

class Vehicle {
    private final String plate;
    private final String type; // "BIKE", "CAR", "TRUCK"
    private final String ownerName;

    // 1. Overloaded Constructor: (plate)
    public Vehicle(String plate) {
        this(plate, "CAR", "Walk-in Guest");
    }

    // 2. Overloaded Constructor: (plate, type)
    public Vehicle(String plate, String type) {
        this(plate, type, "Walk-in Guest");
    }

    // 3. Master Constructor: (plate, type, ownerName)
    public Vehicle(String plate, String type, String ownerName) {
        if (plate == null || plate.isBlank()) {
            throw new IllegalArgumentException("License plate cannot be blank.");
        }
        this.plate = plate.toUpperCase();
        this.type = (type != null && !type.isBlank()) ? type.toUpperCase() : "CAR";
        this.ownerName = (ownerName != null && !ownerName.isBlank()) ? ownerName : "Walk-in Guest";
    }

    // 4. Copy Constructor
    public Vehicle(Vehicle other) {
        this(other.plate, other.type, other.ownerName);
    }

    public String getPlate() {
        return plate;
    }

    public String getType() {
        return type;
    }

    public String getOwnerName() {
        return ownerName;
    }

    @Override
    public String toString() {
        return String.format("%s [%s] (Owner: %s)", plate, type, ownerName);
    }
}

class ParkingTicket {
    // Bitwise flags for optional extras
    public static final int NONE        = 0;      // 000
    public static final int VALET       = 1;      // 001 (1 << 0) -> +$15.00 flat
    public static final int COVERED     = 2;      // 010 (1 << 1) -> +$5.00 per hour
    public static final int EV_CHARGING = 4;      // 100 (1 << 2) -> +$8.00 per hour

    private final Vehicle vehicle;
    private final int extrasFlags;

    public ParkingTicket(Vehicle vehicle, int extrasFlags) {
        // Defensive copy of Vehicle
        this.vehicle = new Vehicle(vehicle);
        this.extrasFlags = extrasFlags;
    }

    // Helper: Hourly rate in CENTS (long) selected using ONLY the ternary operator
    private long getHourlyRateCents() {
        String t = vehicle.getType();
        return t.equals("BIKE")  ? 200L   // $2.00 / hr
             : t.equals("CAR")   ? 500L   // $5.00 / hr
             : t.equals("TRUCK") ? 1000L  // $10.00 / hr
             : 600L;                      // $6.00 / hr default for other vehicles
    }

    // Core calculation in exact integer cents to avoid IEEE-754 floating-point errors
    private long computeTotalCents(int billedHours, String discountCode) {
        if (billedHours < 0) {
            throw new IllegalArgumentException("Parked duration cannot be negative.");
        }
        // Minimum 1 hour charge if parked > 0 time (or 0 hours passed explicitly)
        int effectiveHours = Math.max(1, billedHours);

        // 1. Base parking charge
        long baseCents = effectiveHours * getHourlyRateCents();

        // 2. Bitwise flag checks (&) for extras
        long extrasCents = 0L;
        if ((extrasFlags & VALET) != 0) {
            extrasCents += 1500L;                  // $15.00 flat fee
        }
        if ((extrasFlags & COVERED) != 0) {
            extrasCents += effectiveHours * 500L;  // $5.00 / hr
        }
        if ((extrasFlags & EV_CHARGING) != 0) {
            extrasCents += effectiveHours * 800L;  // $8.00 / hr
        }

        long subtotalCents = baseCents + extrasCents;

        // 3. Apply discount code using exact integer arithmetic + HALF_UP rounding
        long discountCents = 0L;
        if (discountCode != null && !discountCode.isBlank()) {
            switch (discountCode.toUpperCase()) {
                case "SAVE10": // 10% off (rounded HALF_UP to nearest cent)
                    discountCents = (subtotalCents * 10L + 50L) / 100L;
                    break;
                case "VIP25":  // 25% off (rounded HALF_UP to nearest cent)
                    discountCents = (subtotalCents * 25L + 50L) / 100L;
                    break;
                case "FLAT5":  // $5.00 off (capped at subtotal)
                    discountCents = Math.min(500L, subtotalCents);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid discount code: " + discountCode);
            }
        }

        return subtotalCents - discountCents;
    }

    // Format integer cents cleanly into a rounded BigDecimal dollar amount
    private BigDecimal toDollars(long cents) {
        return BigDecimal.valueOf(cents, 2).setScale(2, RoundingMode.HALF_UP);
    }

    // =========================================================================
    // Four Overloaded calculateFee(...) Methods
    // =========================================================================

    // 1. By exact hours (int)
    public BigDecimal calculateFee(int hours) {
        long cents = computeTotalCents(hours, null);
        return toDollars(cents);
    }

    // 2. By total minutes (long) -> rounds partial hours UP (ceiling division: (mins + 59) / 60)
    public BigDecimal calculateFee(long minutes) {
        if (minutes < 0L) {
            throw new IllegalArgumentException("Minutes cannot be negative.");
        }
        int roundedHours = (minutes == 0L) ? 1 : (int) ((minutes + 59L) / 60L);
        return calculateFee(roundedHours);
    }

    // 3. By entry and exit timestamps in epoch milliseconds (long, long)
    public BigDecimal calculateFee(long entryEpochMillis, long exitEpochMillis) {
        if (exitEpochMillis < entryEpochMillis) {
            throw new IllegalArgumentException("Exit time cannot be earlier than entry time.");
        }
        long elapsedMillis = exitEpochMillis - entryEpochMillis;
        // Convert milliseconds to ceiling minutes: (ms + 59_999) / 60_000
        long totalMinutes = (elapsedMillis + 59_999L) / 60_000L;
        return calculateFee(totalMinutes);
    }

    // 4. By minutes + discount code (String)
    public BigDecimal calculateFee(long minutes, String discountCode) {
        if (minutes < 0L) {
            throw new IllegalArgumentException("Minutes cannot be negative.");
        }
        int roundedHours = (minutes == 0L) ? 1 : (int) ((minutes + 59L) / 60L);
        long cents = computeTotalCents(roundedHours, discountCode);
        return toDollars(cents);
    }

    // Helper to decode active bitwise flags for readable receipt output
    public String describeExtras() {
        if (extrasFlags == NONE) return "None";
        StringBuilder sb = new StringBuilder();
        if ((extrasFlags & VALET) != 0) sb.append("VALET ");
        if ((extrasFlags & COVERED) != 0) sb.append("COVERED ");
        if ((extrasFlags & EV_CHARGING) != 0) sb.append("EV_CHARGING ");
        return sb.toString().trim();
    }

    public Vehicle getVehicle() {
        return new Vehicle(vehicle);
    }
}

public class ParkingLotSystem {
    public static void main(String[] args) {
        System.out.println("=== Smart Parking Lot Fee System ===\n");

        // Create 5 vehicles using all overloaded constructors + copy constructor
        Vehicle v1 = new Vehicle("TN-37-AB-1234");                                      // 1-arg (defaults to CAR)
        Vehicle v2 = new Vehicle("TN-37-XY-9876", "BIKE");                              // 2-arg
        Vehicle v3 = new Vehicle("KA-01-MG-5555", "TRUCK", "Ramesh Logistics");         // 3-arg
        Vehicle v4 = new Vehicle("TN-09-EV-2026", "CAR", "Divya Krishnan");             // 3-arg
        Vehicle v5 = new Vehicle(v4);                                                   // Copy constructor

        // 1. Vehicle 1: CAR, Covered parking (flag 2), billed by exact hours (int = 3 hrs)
        // Rate: $5/hr * 3 = $15.00 + Covered ($5/hr * 3 = $15.00) = $30.00
        ParkingTicket t1 = new ParkingTicket(v1, ParkingTicket.COVERED);
        System.out.printf("1. %s%n   Extras: %-25s | Method: calculateFee(3 hrs)          -> Fee: $%s%n%n",
                v1, t1.describeExtras(), t1.calculateFee(3));

        // 2. Vehicle 2: BIKE, No extras (flag 0), billed by minutes (long = 135 mins -> rounds up to 3 hrs)
        // Rate: $2/hr * 3 = $6.00
        ParkingTicket t2 = new ParkingTicket(v2, ParkingTicket.NONE);
        System.out.printf("2. %s%n   Extras: %-25s | Method: calculateFee(135L mins)    -> Fee: $%s%n%n",
                v2, t2.describeExtras(), t2.calculateFee(135L));

        // 3. Vehicle 3: TRUCK, Valet parking (flag 1), billed by entry & exit epoch timestamps (4 hrs 15 mins -> 5 hrs)
        // Rate: $10/hr * 5 = $50.00 + Valet ($15.00 flat) = $65.00
        long entryTime = 1_700_000_000_000L;
        long exitTime  = entryTime + (4L * 60 + 15) * 60_000L; // +255 minutes
        ParkingTicket t3 = new ParkingTicket(v3, ParkingTicket.VALET);
        System.out.printf("3. %s%n   Extras: %-25s | Method: calculateFee(entry, exit)  -> Fee: $%s%n%n",
                v3, t3.describeExtras(), t3.calculateFee(entryTime, exitTime));

        // 4. Vehicle 4: CAR, Covered + EV Charging (flags 2 | 4 = 6), 95 mins (2 hrs) + "SAVE10" (10% off)
        // Base: $5*2=$10 + Covered: $5*2=$10 + EV: $8*2=$16 = $36.00 - 10% ($3.60) = $32.40
        int comboFlags = ParkingTicket.COVERED | ParkingTicket.EV_CHARGING;
        ParkingTicket t4 = new ParkingTicket(v4, comboFlags);
        System.out.printf("4. %s%n   Extras: %-25s | Method: calculateFee(95L, SAVE10)  -> Fee: $%s%n%n",
                v4, t4.describeExtras(), t4.calculateFee(95L, "SAVE10"));

        // 5. Vehicle 5 (Copied from v4): All extras (1 | 2 | 4 = 7), 45 mins (1 hr) + "VIP25" (25% off)
        // Base: $5 + Valet: $15 + Covered: $5 + EV: $8 = $33.00; 25% of $33.00 = $8.25 -> $24.75
        int allExtras = ParkingTicket.VALET | ParkingTicket.COVERED | ParkingTicket.EV_CHARGING;
        ParkingTicket t5 = new ParkingTicket(v5, allExtras);
        System.out.printf("5. %s [Copy]%n   Extras: %-25s | Method: calculateFee(45L, VIP25)   -> Fee: $%s%n",
                v5, t5.describeExtras(), t5.calculateFee(45L, "VIP25"));
    }
}