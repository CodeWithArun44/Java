import java.util.Arrays;
import java.util.List;

public class Q10FixedViewMutationGuard {
    static List<String> resetShiftRoster(String[] roster, String defaultRole) {
        Arrays.fill(roster, defaultRole);
        return Arrays.asList(roster);
    }

    public static void main(String[] args) {
        String[] roster = {"Manager", "Worker", "Guard"};
        List<String> list = resetShiftRoster(roster, "OPEN");

        System.out.println(list);

        list.set(1, "ADMIN");
        System.out.println(Arrays.toString(roster));

        try {
            list.add("NEW");
        } catch (UnsupportedOperationException e) {
            System.out.println("Add operation not allowed");
        }
    }
}
