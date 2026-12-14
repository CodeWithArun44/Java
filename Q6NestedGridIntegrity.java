import java.util.Arrays;

public class Q6NestedGridIntegrity {
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {
        Object[][] sheet1 = {
            {"Java", 100, 95.5},
            {"Python", 90, new Object[]{10, 20}}
        };

        Object[][] sheet2 = {
            {"Java", 100, 95.5},
            {"Python", 90, new Object[]{10, 20}}
        };

        System.out.println(areSheetsEqual(sheet1, sheet2));
        System.out.println(sheetDigest(sheet1));
        System.out.println(sheetDigest(sheet2));
    }
}
