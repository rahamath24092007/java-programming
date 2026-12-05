
class Permissions {

    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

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
        String result = "";

        if (has(current, ENTER))
            result += "ENTER|";

        if (has(current, LOCK))
            result += "LOCK|";

        if (has(current, GUEST))
            result += "GUEST|";

        if (has(current, FREEZE))
            result += "FREEZE|";

        if (result.equals(""))
            return "NONE";

        return result.substring(0, result.length() - 1);
    }
}

public class Q01_SmartLockerPermissions {

    public static void main(String[] args) {

        int p = 0;

        p = Permissions.grant(p, Permissions.ENTER);
        p = Permissions.grant(p, Permissions.GUEST);

        System.out.println(Permissions.describe(p));

        p = Permissions.toggle(p, Permissions.LOCK);
        System.out.println(Permissions.describe(p));

        p = Permissions.revoke(p, Permissions.ENTER);
        System.out.println(Permissions.describe(p));
    }
}
