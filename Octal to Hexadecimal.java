import java.util.Scanner;

public class SimpleOctalToHex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter octal number: ");
        String octal = sc.next();

        // 1. Octal to Binary (3 bits per digit)
        String[] binTable = {"000", "001", "010", "011", "100", "101", "110", "111"};
        String binary = "";
        for (int i = 0; i < octal.length(); i++) {
            binary += binTable[octal.charAt(i) - '0'];
        }

        // 2. Pad with leading 0s to make length a multiple of 4
        while (binary.length() % 4 != 0) {
            binary = "0" + binary;
        }

        // 3. Binary to Hex (4 bits per digit)
        char[] hexTable = "0123456789ABCDEF".toCharArray();
        String hex = "";
        for (int i = 0; i < binary.length(); i += 4) {
            int val = (binary.charAt(i) - '0') * 8
                    + (binary.charAt(i + 1) - '0') * 4
                    + (binary.charAt(i + 2) - '0') * 2
                    + (binary.charAt(i + 3) - '0');
            hex += hexTable[val];
        }

        System.out.println("Binary: " + binary);
        System.out.println("Hexadecimal: " + hex);
        sc.close();
    }
}