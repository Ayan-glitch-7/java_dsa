package _01lectures._12recursion._07recursion;

public class Skip_part_of_string {
    public static void main(String[] args) {
        String ans = skipAppNotApple("baccdappledappdc");
        System.out.println(ans);
    }

    static String skipAppNotApple(String unprocessed) {
        // base case
        if (unprocessed.isEmpty()) {
            return "";
        }

        if (unprocessed.startsWith("app") && !unprocessed.startsWith("apple")) {
            return skipAppNotApple(unprocessed.substring(3));
        } else {
            return unprocessed.charAt(0) + skipAppNotApple(unprocessed.substring(1));
        }
    }
}
