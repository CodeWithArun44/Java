import java.util.Scanner;

public class Program6_HexadecimalEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.next().trim();

        if (hex.startsWith("0x") || hex.startsWith("0X")) {
            hex = hex.substring(2);
        }

        if (!hex.matches("[0-9a-fA-F]+")) {
            System.out.println("Invalid hexadecimal input.");
            return;
        }

        // The last hexadecimal digit determines parity.
        char last = Character.toUpperCase(hex.charAt(hex.length() - 1));
        int value = Character.digit(last, 16);

        System.out.println("The decimal value is " + (value % 2 == 0 ? "Even" : "Odd"));
    }
}