import java.util.Arrays;

class Printer {

    public void print(int x) {
        System.out.println("[Overload: print(int)] -> " + x);
    }

    public void print(long x) {
        System.out.println("[Overload: print(long)] -> " + x);
    }

    public void print(double x) {
        System.out.println("[Overload: print(double)] -> " + x);
    }

    public void print(char x) {
        System.out.println("[Overload: print(char)] -> " + x);
    }

    public void print(String x) {
        System.out.println("[Overload: print(String)] -> " + x);
    }

    public void print(int[] arr) {
        System.out.println("[Overload: print(int[])] -> " + Arrays.toString(arr));
    }

    public void print(Object obj) {
        System.out.println("[Overload: print(Object)] -> " + obj);
    }

    public void print(String... args) {
        System.out.println("[Overload: print(String... varargs)] -> " + Arrays.toString(args));
    }
}

public class PrinterUtility {
    public static void main(String[] args) {
        Printer p = new Printer();

        System.out.println("=== 1. Primitive Widening (short, byte, float) ===");
        short s = 12;
        byte b = 5;
        float f = 3.14f;
        p.print(s);

        p.print(b);

        p.print(f);

        System.out.println("\n=== 2. Wrapper Types & Unboxing (Integer, Character) ===");
        Integer boxedInt = 99;
        Character boxedChar = 'Z';
        p.print(boxedInt);

        p.print(boxedChar);

        System.out.println("\n=== 3. Calling with null ===");

        p.print((String) null);

        System.out.println("\n=== 4. Varargs vs. Explicit String[] Array ===");

        p.print("a", "b");

        p.print(new String[]{"a", "b"});
    }
}