import java.util.Scanner;

public class Program5_BinaryToDecimalManual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binary = sc.next();

        if (!binary.matches("[01]+")) {
            System.out.println("Invalid binary input.");
            return;
        }

        long decimal = 0;
        for (int i = 0; i < binary.length(); i++) {
            int bit = binary.charAt(i) - '0';
            decimal = decimal * 2 + bit;
        }

        System.out.println("Decimal equivalent = " + decimal);
    }
}