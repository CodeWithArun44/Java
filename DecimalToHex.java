import java.util.Scanner;

public class DecimalToHex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int decimal = sc.nextInt();

        if (decimal == 0) {
            System.out.println("Hexadecimal: 0");
            sc.close();
            return;
        }

        int num = decimal;
        boolean isNegative = false;
        if (num < 0) {
            isNegative = true;
            num = -num;
        }

        char[] hexChars = {'0', '1', '2', '3', '4', '5', '6', '7',
                           '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] hex = new char[20];
        int index = 0;

        // Repeatedly divide by 16 and map remainders (0–15) to hex characters
        while (num > 0) {
            int remainder = num % 16;
            hex[index] = hexChars[remainder];
            num = num / 16;
            index++;
        }

        System.out.print("Hexadecimal: " + (isNegative ? "-" : ""));
        // Print remainders in reverse order
        for (int i = index - 1; i >= 0; i--) {
            System.out.print(hex[i]);
        }
        System.out.println();
        sc.close();
    }
}