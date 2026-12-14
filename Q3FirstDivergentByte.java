import java.util.Arrays;

public class Q3FirstDivergentByte {
    static int firstDiffIndex(byte[] primary, byte[] replica) {
        // Returns -1 if identical; if one is a prefix, returns the shorter array's length.
        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {
        byte[] a = {10, 20, 30, 40};
        byte[] b = {10, 20, 35, 40};
        byte[] c = {10, 20, 30};
        byte[] d = {10, 20, 30, 40};

        System.out.println(firstDiffIndex(a, b));
        System.out.println(firstDiffIndex(a, c));
        System.out.println(firstDiffIndex(a, d));
    }
}
