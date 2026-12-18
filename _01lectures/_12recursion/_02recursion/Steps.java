package _01lectures._12recursion._02recursion;

public class Steps {
    public static void main(String[] args) {
        System.out.println(steps(123));
    }

    static int steps(int n) {
        return helper(n, 0);
    }

    private static int helper(int n, int steps) {
        if (n == 0) {
            return steps;
        }

        int rem = n % 10;

        if (rem % 2 == 0) {
            return helper(n / 2, steps + 1);
        } else {
            return helper(n - 1, steps + 1);
        }
    }
}
