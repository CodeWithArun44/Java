import java.util.Scanner;

public class Program7_DecimalToBinaryConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative decimal number: ");
        long number = sc.nextLong();

        if (number < 0) {
            System.out.println("Please enter a non-negative number.");
            return;
        }

        String binary = Long.toBinaryString(number);
        int current = 0;
        int maximum = 0;

        for (char bit : binary.toCharArray()) {
            if (bit == '1') {
                current++;
                maximum = Math.max(maximum, current);
            } else {
                current = 0;
            }
        }

        System.out.println("Binary equivalent = " + binary);
        System.out.println("Maximum consecutive 1s = " + maximum);
    }
}