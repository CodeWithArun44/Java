import java.util.Scanner;

public class BinaryAddition {
    
    public static String addBinary(String a, String b) {
        int i = a.length() - 1;
        int j = b.length() - 1;
        int c = 0;
        int b1, b2, sum;
        String res = "";

        while (i >= 0 || j >= 0 || c != 0) {
            b1 = (i >= 0) ? a.charAt(i) - '0' : 0;
            b2 = (j >= 0) ? b.charAt(j) - '0' : 0;

            sum = b1 + b2 + c;
            c = sum / 2;
            res = (sum % 2) + res;

            i--;
            j--;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary string: ");
        String a = sc.nextLine();

        System.out.print("Enter second binary string: ");
        String b = sc.nextLine();

        String result = addBinary(a, b);
        System.out.println("Sum: " + result);

        sc.close();
    }
}