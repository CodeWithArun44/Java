import java.util.Scanner;

public class Program4_BinaryAdditionOverflow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter fixed bit size: ");
        int width = sc.nextInt();

        if (width < 1) {
            System.out.println("Bit size must be at least 1.");
            return;
        }

        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();

        if (!isBinary(a) || !isBinary(b) || a.length() > width || b.length() > width) {
            System.out.println("Invalid input or number exceeds the fixed bit size.");
            return;
        }

        a = padLeft(a, width);
        b = padLeft(b, width);

        int carry = 0;
        StringBuilder result = new StringBuilder();
        for (int i = width - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0') + (b.charAt(i) - '0') + carry;
            result.append(sum % 2);
            carry = sum / 2;
        }

        String answer = result.reverse().toString();
        System.out.println("Fixed-width sum = " + answer);
        System.out.println("Overflow = " + (carry == 1 ? "Yes" : "No"));
    }

    private static String padLeft(String s, int n) {
        return "0".repeat(n - s.length()) + s;
    }

    private static boolean isBinary(String s) {
        return s.matches("[01]+");
    }
}