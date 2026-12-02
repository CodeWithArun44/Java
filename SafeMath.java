public class SafeMath {

    /**
     * Safely adds two integers, throwing an ArithmeticException if overflow occurs.
     */
    public static int add(int a, int b) {
        // Cast to long to prevent silent 32-bit overflow during addition
        long result = (long) a + (long) b;

        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            throw new ArithmeticException(
                "Integer overflow in add(" + a + ", " + b + "): result " + result + " exceeds int range."
            );
        }
        return (int) result;
    }

    /**
     * Safely multiplies two integers, throwing an ArithmeticException if overflow occurs.
     */
    public static int multiply(int a, int b) {
        // Cast to long to prevent silent 32-bit overflow during multiplication
        long result = (long) a * (long) b;

        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            throw new ArithmeticException(
                "Integer overflow in multiply(" + a + ", " + b + "): result " + result + " exceeds int range."
            );
        }
        return (int) result;
    }

    /**
     * Safely converts an int to a byte, throwing an ArithmeticException if truncation occurs.
     */
    public static byte toByte(int value) {
        if (value > Byte.MAX_VALUE || value < Byte.MIN_VALUE) {
            throw new ArithmeticException(
                "Byte truncation in toByte(" + value + "): value is outside valid byte range [-128, 127]."
            );
        }
        return (byte) value;
    }

    public static void main(String[] args) {
        System.out.println("=== Testing SafeMath ===");

        // 1. Valid Operations Test
        try {
            System.out.println("Valid Add (500 + 250): " + add(500, 250));
            System.out.println("Valid Multiply (100 * 20): " + multiply(100, 20));
            System.out.println("Valid toByte (120): " + toByte(120));
        } catch (ArithmeticException e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        }

        System.out.println("\n=== Testing Overflow & Truncation Cases ===");

        // 2. Test Integer.MAX_VALUE + 1
        try {
            System.out.print("Testing Integer.MAX_VALUE + 1 -> ");
            int res = add(Integer.MAX_VALUE, 1);
            System.out.println(res);
        } catch (ArithmeticException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }

        // 3. Test 100000 * 100000
        try {
            System.out.print("Testing 100000 * 100000 -> ");
            int res = multiply(100000, 100000);
            System.out.println(res);
        } catch (ArithmeticException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }

        // 4. Test toByte(200)
        try {
            System.out.print("Testing toByte(200) -> ");
            byte res = toByte(200);
            System.out.println(res);
        } catch (ArithmeticException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }
}