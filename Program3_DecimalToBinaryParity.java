import java.util.Scanner;

public class Program3_DecimalToBinaryParity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative decimal number: ");
        long number = sc.nextLong();

        if (number < 0) {
            System.out.println("Please enter a non-negative number.");
            return;
        }

        String binary = Long.toBinaryString(number);
        int ones = 0;
        for (char bit : binary.toCharArray()) {
            if (bit == '1') ones++;
        }

        System.out.println("Binary equivalent = " + binary);
        System.out.println("Number of 1s = " + ones);
        System.out.println("Parity = " + (ones % 2 == 0 ? "Even" : "Odd"));
    }
}