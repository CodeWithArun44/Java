import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int decimal = sc.nextInt();

        if (decimal == 0) {
            System.out.println("Binary: 0");
            return;
        }

        int num = decimal;
        boolean isNegative = false;
        if (num < 0) {
            isNegative = true;
            num = -num;
        }

        int[] binary = new int[32];
        int index = 0;

        // Repeatedly divide by 2 and store remainders
        while (num > 0) {
            binary[index] = num % 2;
            num = num / 2;
            index++;
        }

        System.out.print("Binary: " + (isNegative ? "-" : ""));
        // Print remainders in reverse order
        for (int i = index - 1; i >= 0; i--) {
            System.out.print(binary[i]);
        }
        System.out.println();
        sc.close();
    }
}