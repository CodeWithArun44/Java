public class BitTricks {

    // a) Swap two int values using only ^ (XOR) and print them
    public static void swap(int a, int b) {
        System.out.print("Before swap: a = " + a + ", b = " + b + "  -->  ");
        if (a != b) { // Guard against swapping the exact same variable reference
            a = a ^ b;
            b = a ^ b;
            a = a ^ b;
        }
        System.out.println("After swap: a = " + a + ", b = " + b);
    }

    // b) Check if n is a power of two using a single bitwise expression
    public static boolean isPowerOfTwo(int n) {
        return (n > 0) && ((n & (n - 1)) == 0);
    }

    // c) Count the number of set bits (1s) in 32-bit binary representation
    public static int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            n = n & (n - 1); // Clears the lowest set bit in each iteration
            count++;
        }
        return count;
    }

    // d) Check if n is odd using & (AND)
    public static boolean isOdd(int n) {
        return (n & 1) == 1;
    }

    // e1) Multiply by 8 using left shift (<< 3, since 2^3 = 8)
    public static int multiplyBy8(int n) {
        return n << 3;
    }

    // e2) Divide by 4 using arithmetic right shift (>> 2, since 2^2 = 4)
    public static int divideBy4(int n) {
        return n >> 2;
    }

    // e3) Demonstrate difference between >> (signed) and >>> (unsigned) right shift
    public static void compareRightShifts(int n) {
        int arithmeticShift = n >> 2;  // Preserves sign bit (fills left with 1s if negative)
        int logicalShift = n >>> 2;    // Fills left with 0s regardless of sign
        System.out.println("Number: " + n 
            + " | Signed (n >> 2): " + arithmeticShift 
            + " | Unsigned (n >>> 2): " + logicalShift);
    }

    public static void main(String[] args) {
        // Test values covering positive, zero, power of 2, odd, and negative numbers
        int[] testValues = {16, 7, 0, -16, 25};

        System.out.println("=== a) XOR Swap ===");
        swap(16, 7);
        swap(0, -16);
        swap(25, 100);
        swap(-5, -12);
        swap(42, 42);

        System.out.println("\n=== b) isPowerOfTwo(n) ===");
        for (int n : testValues) {
            System.out.println("n = " + n + " -> " + isPowerOfTwo(n));
        }

        System.out.println("\n=== c) countSetBits(n) ===");
        for (int n : testValues) {
            System.out.println("n = " + n + " -> Set bits: " + countSetBits(n));
        }

        System.out.println("\n=== d) isOdd(n) ===");
        for (int n : testValues) {
            System.out.println("n = " + n + " -> " + isOdd(n));
        }

        System.out.println("\n=== e) Bit Shifts (multiplyBy8, divideBy4, and >> vs >>>) ===");
        for (int n : testValues) {
            System.out.println("n = " + n 
                + " | multiplyBy8: " + multiplyBy8(n) 
                + " | divideBy4: " + divideBy4(n));
        }

        System.out.println("\n--- Comparing >> vs >>> on Negative Numbers ---");
        compareRightShifts(-16);
        compareRightShifts(-1);
        compareRightShifts(-100);
        compareRightShifts(16);  // Positive comparison
        compareRightShifts(-8);
    }
}