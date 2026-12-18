package _01lectures._12recursion._08recursion;

public class Permutation_count {
    public static void main(String[] args) {
        System.out.println(permutationCount("", "abcd"));
    }

    static int permutationCount(String p, String up) {
        // Base case
        if (up.isEmpty()) {
            return 1;
        }

        int count = 0;
        char ch = up.charAt(0);

        for (int i = 0; i <= p.length(); i++) {
            String first = p.substring(0, i);
            String second = p.substring(i, p.length());

            count = count + permutationCount(
                first + ch + second,
                up.substring(1)
            );
        }

        return count;
    }
}
