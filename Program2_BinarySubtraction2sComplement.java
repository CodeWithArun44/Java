import java.util.Scanner;

public class Program2_BinarySubtraction2sComplement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number (minuend): ");
        String a = sc.next();
        System.out.print("Enter second binary number (subtrahend): ");
        String b = sc.next();

        if (!isBinary(a) || !isBinary(b)) {
            System.out.println("Invalid binary input.");
            return;
        }

        int width = Math.max(a.length(), b.length());
        a = padLeft(a, width);
        b = padLeft(b, width);

        // Find 2's complement of b: invert every bit, then add 1.
        StringBuilder inverted = new StringBuilder();
        for (int i = 0; i < width; i++) {
            inverted.append(b.charAt(i) == '0' ? '1' : '0');
        }

        String twosComplement = addFixedWidth(inverted.toString(), "1".repeat(width));
        // Keep only the lowest 'width' bits.
        twosComplement = twosComplement.substring(twosComplement.length() - width);

        String sum = addFixedWidth(a, twosComplement);
        boolean noBorrow = sum.charAt(0) == '1';
        String answer = sum.substring(sum.length() - width);

        System.out.println("2's complement of second number = " + twosComplement);
        if (noBorrow) {
            System.out.println("Difference = " + answer);
        } else {
            // Negative result: take 2's complement to display its magnitude.
            String magnitude = twosComplementOf(answer);
            System.out.println("Difference = -" + stripLeadingZeros(magnitude));
        }
    }

    private static String addFixedWidth(String x, String y) {
        int carry = 0;
        StringBuilder result = new StringBuilder();
        int i = x.length() - 1, j = y.length() - 1;

        while (i >= 0 || j >= 0) {
            int p = i >= 0 ? x.charAt(i--) - '0' : 0;
            int q = j >= 0 ? y.charAt(j--) - '0' : 0;
            int sum = p + q + carry;
            result.append(sum % 2);
            carry = sum / 2;
        }
        if (carry > 0) result.append(carry);
        return result.reverse().toString();
    }

    private static String twosComplementOf(String s) {
        StringBuilder inv = new StringBuilder();
        for (char c : s.toCharArray()) inv.append(c == '0' ? '1' : '0');
        String plusOne = addFixedWidth(inv.toString(), "1".repeat(s.length()));
        return plusOne.substring(plusOne.length() - s.length());
    }

    private static String padLeft(String s, int n) {
        return "0".repeat(n - s.length()) + s;
    }

    private static String stripLeadingZeros(String s) {
        String t = s.replaceFirst("^0+(?!$)", "");
        return t.isEmpty() ? "0" : t;
    }

    private static boolean isBinary(String s) {
        return s.matches("[01]+");
    }
}