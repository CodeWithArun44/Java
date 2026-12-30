import java.util.Scanner;

public class BinaryToOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        long binary = sc.nextLong();

        if (binary == 0) {
            System.out.println("Octal: 0");
            return;
        }

        // Step 1: Convert Binary to Decimal manually
        long temp = binary;
        int decimal = 0;
        int power = 1; // Represents 2^0, 2^1, 2^2, ...

        while (temp > 0) {
            int lastDigit = (int) (temp % 10);
            if (lastDigit != 0 && lastDigit != 1) {
                System.out.println("Error: Invalid binary digit found.");
                sc.close();
                return;
            }
            decimal = decimal + (lastDigit * power);
            power = power * 2;
            temp = temp / 10;
        }

        // Step 2: Convert Decimal to Octal manually
        int[] octal = new int[20];
        int index = 0;

        while (decimal > 0) {
            octal[index] = decimal % 8;
            decimal = decimal / 8;
            index++;
        }

        System.out.print("Octal: ");
        // Print remainders in reverse order
        for (int i = index - 1; i >= 0; i--) {
            System.out.print(octal[i]);
        }
        System.out.println();
        sc.close();
    }
}