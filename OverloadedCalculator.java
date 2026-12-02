import java.util.Arrays;

class Calculator {

    // =========================================================================
    // Overloaded add(...) methods
    // =========================================================================

    // 1. Two int values
    public int add(int a, int b) {
        System.out.print("[Overload: add(int, int)] -> ");
        return a + b;
    }

    // 2. Two double values
    public double add(double a, double b) {
        System.out.print("[Overload: add(double, double)] -> ");
        return a + b;
    }

    // 3. int and double
    public double add(int a, double b) {
        System.out.print("[Overload: add(int, double)] -> ");
        return a + b;
    }

    // 4. Three values (three int values)
    public int add(int a, int b, int c) {
        System.out.print("[Overload: add(int, int, int)] -> ");
        return a + b + c;
    }

    // 5. Any number of int values using varargs
    public int add(int... numbers) {
        System.out.print("[Overload: add(int... varargs) with " + Arrays.toString(numbers) + "] -> ");
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        return sum;
    }

    // =========================================================================
    // Overloaded area(...) methods
    // =========================================================================

    // 1. Circle area: pi * r^2
    public double area(double radius) {
        System.out.print("[Overload: area(double radius) - Circle] -> ");
        return Math.PI * radius * radius;
    }

    // 2. Rectangle area: length * width
    public double area(double length, double width) {
        System.out.print("[Overload: area(double length, double width) - Rectangle] -> ");
        return length * width;
    }

    // 3. Triangle area: 0.5 * base * height (boolean flag differentiates signature from rectangle)
    public double area(double base, double height, boolean isTriangle) {
        System.out.print("[Overload: area(double base, double height, boolean) - Triangle] -> ");
        if (!isTriangle) {
            throw new IllegalArgumentException("isTriangle flag must be true for triangle area calculation.");
        }
        return 0.5 * base * height;
    }
}

public class OverloadedCalculator {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("=== 1. Standard Overloaded add() Calls ===");
        System.out.println(calc.add(10, 20));               // Exact match: add(int, int)
        System.out.println(calc.add(4.5, 3.2));             // Exact match: add(double, double)
        System.out.println(calc.add(5, 2.5));               // Exact match: add(int, double)
        System.out.println(calc.add(1, 2, 3));              // Exact match: add(int, int, int)
        System.out.println(calc.add(10, 20, 30, 40, 50));   // Varargs match: add(int...)

        System.out.println("\n=== 2. Tricky Overloaded add() Calls ===");

        // Tricky Call A: add(5, 10L)
        // Chosen overload: add(int, double)
        // Why: There is no add(int, long). Java widens 'long' (10L) to 'double' (10.0)
        // during Phase 1 (strict/loose invocation without varargs), matching add(int, double)
        // rather than add(double, double) because 'int' -> 'int' is a more specific match than 'int' -> 'double'.
        System.out.println("add(5, 10L)   : " + calc.add(5, 10L));

        // Tricky Call B: add('a', 1)
        // Chosen overload: add(int, int)
        // Why: 'char' ('a' = ASCII 97) undergoes primitive widening to 'int', giving (int, int),
        // which is an exact match after widening without needing varargs.
        System.out.println("add('a', 1)   : " + calc.add('a', 1));

        // Tricky Call C: add()
        // Chosen overload: add(int...)
        // Why: Zero arguments only matches the varargs parameter (receiving an empty int[0] array).
        System.out.println("add()         : " + calc.add());

        // Tricky Call D: add(7)
        // Chosen overload: add(int...)
        // Why: Single argument only matches varargs (receiving new int[]{7}).
        System.out.println("add(7)        : " + calc.add(7));

        System.out.println("\n=== 3. Overloaded area() Calls ===");
        System.out.printf("Circle (r=5.0)            : %.2f%n", calc.area(5.0));
        System.out.printf("Rectangle (4.0 x 6.0)     : %.2f%n", calc.area(4.0, 6.0));
        System.out.printf("Triangle (b=4.0, h=6.0)   : %.2f%n", calc.area(4.0, 6.0, true));
    }
}