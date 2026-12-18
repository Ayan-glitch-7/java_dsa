package _01lectures._12recursion._07recursion;

public class Skip_character_return {
    public static void main(String[] args) {
        String ans = skip("baccdadadc");
        System.out.println(ans);
    }

    static String skip(String unProcessed) {
        // base case
        if (unProcessed.isEmpty()) {
            return "";
        }

        char ch = unProcessed.charAt(0);

        if (ch == 'a') {
            return skip(unProcessed.substring(1));
        } else {
            return ch + skip(unProcessed.substring(1));
        }
    }
}
