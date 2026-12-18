package _01lectures._12recursion._07recursion;

public class Skip_string {
    public static void main(String[] args) {
        String ans = skipApple("baccdappledadc");
        System.out.println(ans);
    }

    static String skipApple(String unprocessed) {
        // base case
        if (unprocessed.isEmpty()) {
            return "";
        }

        if (unprocessed.startsWith("apple")) {
            return skipApple(unprocessed.substring(5));
        } else {
            return unprocessed.charAt(0) + skipApple(unprocessed.substring(1));
        }
    }
}
