package _01lectures._12recursion._07recursion;

public class Skip_character {
    public static void main(String[] args) {
        skip(" ", "baccdadadc");
    }

    static void skip(String processed, String unProcessed) {
        // base case
        if (unProcessed.isEmpty()) {
            System.out.println(processed);
            return;
        }

        char ch = unProcessed.charAt(0);

        if (ch == 'a') {
            skip(processed, unProcessed.substring(1));
        } else {
            skip(processed + ch, unProcessed.substring(1));
        }
    }
}
