class Permissions {

    static int grant(int current, int flag) {
        return current | flag;
    }

    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    static String describe(int current) {
        String s = "";

        if (has(current, 1))
            s += "ENTER|";

        if (has(current, 2))
            s += "LOCK|";

        if (has(current, 4))
            s += "GUEST|";

        if (has(current, 8))
            s += "FREEZE|";

        if (s.equals(""))
            return "NONE";

        return s.substring(0, s.length() - 1);
    }

    public static void main(String[] args) {

        int p = 0;

        p = grant(p, 1);
        p = grant(p, 4);
        System.out.println(describe(p));

        p = toggle(p, 2);
        System.out.println(describe(p));

        p = revoke(p, 1);
        System.out.println(describe(p));
    }
}