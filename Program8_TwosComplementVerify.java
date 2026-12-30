import java.util.Scanner;

public class Program8_TwosComplementVerify {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binary = sc.next();

        if (!binary.matches("[01]+")) {
            System.out.println("Invalid binary input.");
            return;
        }

        StringBuilder inverted = new StringBuilder();
        for (char bit : binary.toCharArray()) {
            inverted.append(bit == '0' ? '1' : '0');
        }

        StringBuilder result = new StringBuilder();
        int carry = 1;
        for (int i = inverted.length() - 1; i >= 0; i--) {
            int sum = (inverted.charAt(i) - '0') + carry;
            result.append(sum % 2);
            carry = sum / 2;
        }
        String twosComplement = result.reverse().toString();

        // Add original and its 2's complement, keeping the original bit width.
        int addCarry = 0;
        StringBuilder verification = new StringBuilder();
        for (int i = binary.length() - 1; i >= 0; i--) {
            int sum = (binary.charAt(i) - '0')
                    + (twosComplement.charAt(i) - '0') + addCarry;
            verification.append(sum % 2);
            addCarry = sum / 2;
        }

        String lowBits = verification.reverse().toString();
        System.out.println("2's complement = " + twosComplement);
        System.out.println("Original + 2's complement = " + lowBits
                + " (carry out = " + addCarry + ")");
        System.out.println("Verification: " +
                (lowBits.matches("0+") ? "Correct (result is zero)" :
                        "Check the fixed-width representation"));
    }
}