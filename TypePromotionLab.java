public class TypePromotionLab {

    // Overloaded methods to prove the exact compile-time type of each expression
    public static String getStaticType(byte val)    { return "byte"; }
    public static String getStaticType(short val)   { return "short"; }
    public static String getStaticType(char val)    { return "char"; }
    public static String getStaticType(int val)     { return "int"; }
    public static String getStaticType(long val)    { return "long"; }
    public static String getStaticType(float val)   { return "float"; }
    public static String getStaticType(double val)  { return "double"; }

    // Helper using Object autoboxing to verify the runtime class type
    public static String getRuntimeClass(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static void main(String[] args) {
        System.out.println("=== Java Type Promotion & Conversion Lab ===\n");

        // 1. byte + byte yields int
        byte b1 = 10;
        byte b2 = 20;
        // byte b3 = b1 + b2; // Compile-time error: incompatible types: possible lossy conversion from int to byte
        System.out.println("1. byte + byte yields int:");
        System.out.println("   Expression: (byte)10 + (byte)20");
        System.out.println("   Value: " + (b1 + b2));
        System.out.println("   Compile-time Type: " + getStaticType(b1 + b2)
                         + " | Runtime Boxed Class: " + getRuntimeClass(b1 + b2));
        System.out.println();

        // 2. char + int yields int
        char ch = 'A'; // ASCII 65
        int num = 5;
        System.out.println("2. char + int yields int:");
        System.out.println("   Expression: 'A' (65) + 5");
        System.out.println("   Value: " + (ch + num));
        System.out.println("   Compile-time Type: " + getStaticType(ch + num)
                         + " | Runtime Boxed Class: " + getRuntimeClass(ch + num));
        System.out.println();

        // 3. Compound assignment (x *= 2.5) silently truncates
        int x = 5;
        // x = x * 2.5; // Compile-time error: possible lossy conversion from double to int
        x *= 2.5;       // Equivalent to: x = (int)(x * 2.5) -> (int)(12.5) -> 12
        System.out.println("3. Compound assignment (x *= 2.5) silently truncates:");
        System.out.println("   Initial int x = 5; after x *= 2.5 (mathematically 12.5):");
        System.out.println("   Value: " + x + " (decimal .5 was truncated)");
        System.out.println("   Compile-time Type: " + getStaticType(x)
                         + " | Runtime Boxed Class: " + getRuntimeClass(x));
        System.out.println();

        // 4. Integer division versus floating-point division
        int a = 7;
        int b = 2;
        System.out.println("4. Integer division vs. Floating-point division:");
        System.out.println("   Integer division (7 / 2)        -> Value: " + (a / b)
                         + " | Type: " + getStaticType(a / b)
                         + " (" + getRuntimeClass(a / b) + ")");
        System.out.println("   Floating-point division (7 / 2.0) -> Value: " + (a / 2.0)
                         + " | Type: " + getStaticType(a / 2.0)
                         + " (" + getRuntimeClass(a / 2.0) + ")");
        System.out.println();

        // 5. int to float conversion loses precision for large values
        int exactLargeInt = 123456789;
        float convertedFloat = exactLargeInt; // Widening primitive conversion, but loses precision!
        int roundTripInt = (int) convertedFloat;
        System.out.println("5. int to float conversion loses precision for large values:");
        System.out.println("   Original int value  : " + exactLargeInt + " | Type: " + getStaticType(exactLargeInt));
        System.out.println("   Converted float     : " + String.format("%.0f", convertedFloat)
                         + " | Type: " + getStaticType(convertedFloat)
                         + " (" + getRuntimeClass(convertedFloat) + ")");
        System.out.println("   Cast back to int    : " + roundTripInt
                         + " (Precision lost: difference of " + (exactLargeInt - roundTripInt) + ")");
    }
}