import java.util.Scanner;

public class Program1_BinaryAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();

        if (!isBinary(a) || !isBinary(b)) {
            System.out.println("Invalid binary input.");
            return;
        }

        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        StringBuilder result = new StringBuilder();

        while (i >= 0 || j >= 0 || carry != 0) {
            int bitA = (i >= 0) ? a.charAt(i--) - '0' : 0;
            int bitB = (j >= 0) ? b.charAt(j--) - '0' : 0;

            int sum = bitA + bitB + carry;
            result.append(sum % 2);
            carry = sum / 2;
        }

        System.out.println("Sum = " + result.reverse());
    }

    private static boolean isBinary(String s) {
        return s.matches("[01]+");
    }
}